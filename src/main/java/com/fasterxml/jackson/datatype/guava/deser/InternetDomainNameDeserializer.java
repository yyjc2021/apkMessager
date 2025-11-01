package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import p000X.C18N;
import p000X.C4MV;
import p000X.C83813ur;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class InternetDomainNameDeserializer extends FromStringDeserializer {
    public static final InternetDomainNameDeserializer A00 = new InternetDomainNameDeserializer();
    public static final long serialVersionUID = 1;

    public InternetDomainNameDeserializer() {
        super(C83813ur.class);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public /* bridge */ /* synthetic */ Object A16(C4MV c4mv, String str) {
        boolean z;
        CharMatcher charMatcher = C83813ur.A02;
        Preconditions.checkNotNull(str);
        C83813ur c83813ur = new C83813ur();
        String lowerCase = Ascii.toLowerCase(C83813ur.A02.replaceFrom(str, '.'));
        if (lowerCase.endsWith(".")) {
            lowerCase = lowerCase.substring(0, lowerCase.length() - 1);
        }
        Preconditions.checkArgument(lowerCase.length() <= 253, "Domain name too long: '%s':", lowerCase);
        c83813ur.A01 = lowerCase;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(new Splitter.C04045(C83813ur.A03, lowerCase));
        c83813ur.A00 = immutableListCopyOf;
        Preconditions.checkArgument(immutableListCopyOf.size() <= 127, "Domain has too many parts: '%s'", lowerCase);
        int size = immutableListCopyOf.size() - 1;
        if (!C83813ur.A00(C18N.A0w(immutableListCopyOf, size), true)) {
            z = false;
            break;
        }
        for (int i = 0; i < size; i++) {
            if (!C83813ur.A00(C18N.A0w(immutableListCopyOf, i), false)) {
                z = false;
                break;
            }
        }
        z = true;
        Preconditions.checkArgument(z, "Not a valid domain name: '%s'", lowerCase);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c83813ur;
    }
}
