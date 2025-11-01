package p000X;

/* renamed from: X.NNl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48724NNl {
    public static final void A00(NG9 ng9, C99544kt c99544kt) {
        C48688NKo c48688NKo = ng9.A07.A06.A00;
        C24750yX.A0G(c48688NKo, 0);
        c99544kt.A02(AbstractC165637oT.A0w("bio_type", C48688NKo.A00(c48688NKo), C18N.A17("bio_permission", C48688NKo.A01(c48688NKo))));
    }

    public static final void A01(NG9 ng9, C99544kt c99544kt) {
        c99544kt.A02(C05A.A07(AbstractC93754aD.A1b("additional_requests", AbstractC12100Xa.A0b(", ", "[", "]", ng9.A07.A06.A01, OPT.A00, -1))));
    }

    public static final void A02(NG9 ng9, C99544kt c99544kt) {
        Integer num;
        String strA00;
        if (AbstractC44811L6q.A1W(ng9.A0D, AbstractC47622MlR.A02)) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            if (c48213Mw2.A05.A03 != MHL.A03) {
                num = C0RG.A0N;
            } else {
                Integer num2 = c48213Mw2.A06.A00.A01;
                if (num2 != C0RG.A0C) {
                    num = C0RG.A0Y;
                    if (num2 != num) {
                        strA00 = "";
                    }
                    c99544kt.A01("vault_creation_error", strA00);
                }
                num = C0RG.A00;
            }
        } else {
            num = C0RG.A0C;
        }
        strA00 = AbstractC47051MbV.A00(num);
        c99544kt.A01("vault_creation_error", strA00);
    }

    public static final void A03(NG9 ng9, C99544kt c99544kt) {
        Integer num;
        String strA00;
        if (AbstractC44811L6q.A1W(ng9.A0D, AbstractC47622MlR.A03)) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            if (c48213Mw2.A05.A03 != MHL.A03) {
                num = C0RG.A0N;
            } else {
                Integer num2 = c48213Mw2.A06.A00.A01;
                if (num2 != C0RG.A0C) {
                    num = C0RG.A0Y;
                    if (num2 != num) {
                        strA00 = "";
                    }
                    c99544kt.A01("vault_upgrade_error", strA00);
                }
                num = C0RG.A00;
            }
        } else {
            num = C0RG.A0C;
        }
        strA00 = AbstractC47051MbV.A00(num);
        c99544kt.A01("vault_upgrade_error", strA00);
    }

    public static final void A04(NG9 ng9, C99544kt c99544kt) {
        Integer num;
        String strA00;
        if (AbstractC44811L6q.A1W(ng9.A0D, AbstractC47622MlR.A04)) {
            Integer num2 = ng9.A07.A06.A00.A01;
            if (num2 != C0RG.A0C) {
                num = C0RG.A0Y;
                if (num2 != num) {
                    strA00 = "";
                }
                c99544kt.A01("vault_usage_error", strA00);
            }
            num = C0RG.A00;
        } else {
            num = C0RG.A0C;
        }
        strA00 = AbstractC47051MbV.A00(num);
        c99544kt.A01("vault_usage_error", strA00);
    }
}
