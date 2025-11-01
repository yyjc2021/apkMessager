package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import com.google.common.base.Preconditions;
import java.util.Locale;
import p000X.AbstractC63062tG;
import p000X.C18O;
import p000X.C1JD;
import p000X.C4MV;

/* loaded from: classes2.dex */
public class HashCodeDeserializer extends FromStringDeserializer {
    public static final HashCodeDeserializer A00 = new HashCodeDeserializer();
    public static final long serialVersionUID = 1;

    public HashCodeDeserializer() {
        super(AbstractC63062tG.class);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public /* bridge */ /* synthetic */ Object A16(C4MV c4mv, String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        Preconditions.checkArgument(C18O.A1U(length, 2), "input string (%s) must have at least 2 characters", lowerCase);
        Preconditions.checkArgument(length % 2 == 0, "input string (%s) must have an even number of characters", lowerCase);
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((AbstractC63062tG.A00(lowerCase.charAt(i)) << 4) + AbstractC63062tG.A00(lowerCase.charAt(i + 1)));
        }
        return new C1JD(bArr);
    }
}
