/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.scandit.datacapture.idcaptureextendedsample.ui.result;

import android.graphics.Bitmap;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Collection;

public class CaptureResult {
    private final ArrayList<Entry> entries;
    @Nullable private final Bitmap idFrontImage;
    @Nullable private final Bitmap idBackImage;

    public CaptureResult(
            Collection<Entry> entries,
            @Nullable Bitmap idFrontImage,
            @Nullable Bitmap idBackImage
    ) {
        this.entries = new ArrayList<>(entries);
        this.idFrontImage = idFrontImage;
        this.idBackImage = idBackImage;
    }

    public ArrayList<Entry> getEntries() {
        return entries;
    }

    @Nullable
    public Bitmap getIdFrontImage() {
        return idFrontImage;
    }

    @Nullable
    public Bitmap getIdBackImage() {
        return idBackImage;
    }

    public static class Entry {
        private final String key;

        private final String value;

        public Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public String getValue() {
            return value;
        }
    }
}
