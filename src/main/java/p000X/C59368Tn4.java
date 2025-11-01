package p000X;

import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tn4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59368Tn4 implements InterfaceC60082U6z {
    public static final C59368Tn4 A01;
    public static final String A02;
    public static final Set A03;
    public String A00;

    static {
        String strA00 = A00("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        A02 = strA00;
        A00("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        A00("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        A03 = Collections.unmodifiableSet(AnonymousClass001.A0y(new TGQ[]{new TGQ("proto"), new TGQ("json")}));
        C59368Tn4 c59368Tn4 = new C59368Tn4();
        c59368Tn4.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c59368Tn4;
    }

    public static String A00(String str, String str2) {
        int length = str.length();
        int length2 = str2.length();
        int i = length - length2;
        if (i < 0 || i > 1) {
            throw AnonymousClass001.A0L("Invalid input received");
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(length + length2);
        for (int i2 = 0; i2 < length; i2++) {
            sbA0l.append(str.charAt(i2));
            if (length2 > i2) {
                sbA0l.append(str2.charAt(i2));
            }
        }
        return sbA0l.toString();
    }
}
