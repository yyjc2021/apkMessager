package com.facebook.richdocument.fonts;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Objects;
import java.util.List;
import p000X.AbstractC36437HSs;

/* loaded from: classes9.dex */
public class FontResourceCache$FontResourceEntry {

    @JsonProperty("fonts")
    public final List<String> mFonts;

    @JsonProperty("name")
    public final String mName;

    @JsonProperty(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)
    public final String mVersion;

    @JsonCreator
    public FontResourceCache$FontResourceEntry(@JsonProperty("name") String str, @JsonProperty(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY) String str2, @JsonProperty("fonts") List list) {
        this.mName = str;
        this.mVersion = str2;
        this.mFonts = list;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FontResourceCache$FontResourceEntry)) {
            return super.equals(obj);
        }
        FontResourceCache$FontResourceEntry fontResourceCache$FontResourceEntry = (FontResourceCache$FontResourceEntry) obj;
        return Objects.equal(this.mName, fontResourceCache$FontResourceEntry.mName) && Objects.equal(this.mVersion, fontResourceCache$FontResourceEntry.mVersion) && Objects.equal(this.mFonts, fontResourceCache$FontResourceEntry.mFonts);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.mName, this.mVersion, this.mFonts);
    }
}
