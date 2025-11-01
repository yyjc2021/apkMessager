package p000X;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;

/* renamed from: X.1Lb */
/* loaded from: classes2.dex */
public final class C29851Lb extends C49G {
    public final C273418w A00 = C273518x.A00(16424);
    public final C273418w A01 = C273518x.A00(65663);
    public final C0K4 A02 = AnonymousClass016.A01(new C2r6(this, 10));

    @Override // p000X.C49G
    public void A00(C99034jw c99034jw, C06T c06t) {
        String strValueOf;
        String plainString;
        String strA03;
        int i = 0;
        C99314kT c99314kT = (C99314kT) this.A02.getValue();
        if (c99314kT == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            C06U.A00().AQq(c06t, stringWriter);
            if (AbstractC18130li.A0V(C24750yX.A03(stringWriter), "fb_creation_", false)) {
                int i2 = c06t.A00;
                while (true) {
                    if (i >= i2) {
                        strValueOf = "";
                        break;
                    } else {
                        if (C24750yX.areEqual(c06t.A0G(i), "name")) {
                            strValueOf = String.valueOf(c06t.A0E(i));
                            break;
                        }
                        i++;
                    }
                }
                int i3 = c06t.A00;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        plainString = "";
                        break;
                    }
                    if (C24750yX.areEqual(c06t.A0G(i4), "time")) {
                        Object objA0E = c06t.A0E(i4);
                        if (objA0E instanceof Double) {
                            plainString = new BigDecimal(String.valueOf(((Number) objA0E).doubleValue() * 1000.0d)).toPlainString();
                            C24750yX.A0C(plainString);
                            break;
                        }
                    }
                    i4++;
                }
                int i5 = c06t.A00;
                int i6 = 0;
                while (true) {
                    if (i6 >= i5) {
                        strA03 = "";
                        break;
                    }
                    if (C24750yX.areEqual(c06t.A0G(i6), "extra")) {
                        Object objA0E2 = c06t.A0E(i6);
                        if (objA0E2 instanceof C06T) {
                            try {
                                StringWriter stringWriter2 = new StringWriter();
                                C06U.A00().AQq((C0n4) objA0E2, stringWriter2);
                                strA03 = C24750yX.A03(stringWriter2);
                                break;
                            } catch (IOException unused) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                    i6++;
                }
                C273418w.A07(this.A00).A04(new OFS(C1BN.A03(), c99314kT, strValueOf, plainString, strA03));
            }
        } catch (IOException unused2) {
        }
    }
}
