package com.crossapp.graphql.facebook.enums.stringdefs;

import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56227Rya;

/* loaded from: classes11.dex */
public final class GraphQLIGThreadItemTypeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[60];
        System.arraycopy(AbstractC56227Rya.A0s(), 0, strArr, 0, 27);
        AbstractC56227Rya.A09(strArr);
        A00 = AbstractC50865Og0.A16(new String[]{"TEXT", "UNSUPPORTED", "VIDEO_CALL_EVENT", "VOICE_MEDIA", "XMA", "XMA_REEL_SHARE"}, strArr, 0, 54, 6);
    }

    public static final Set getSet() {
        return A00;
    }
}
