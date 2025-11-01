package p000X;

import java.util.Map;

/* renamed from: X.SLn */
/* loaded from: classes11.dex */
public final class C56612SLn extends H08 {
    public static final C58942lE A01 = ECF.A0z("systemFolderId", (byte) 8, 1);
    public static final C58942lE A02 = ECF.A0z("userCreatedId", (byte) 10, 2);
    public static final Map A00 = AnonymousClass001.A0w();

    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        short s = c58942lE.A03;
        if (s != 1) {
            if (s == 2 && c58942lE.A00 == A02.A00) {
                return AbstractC30253EFc.A0C(abstractC30253EFc);
            }
        } else if (c58942lE.A00 == A01.A00) {
            switch (abstractC30253EFc.A0f()) {
                case 0:
                    return SYJ.INBOX;
                case 1:
                    return SYJ.PENDING;
                case 2:
                    return SYJ.OTHER;
                case 3:
                    return SYJ.SPAM;
                case 4:
                    return SYJ.HIDDEN;
                case 5:
                    return SYJ.LEGACY;
                case 6:
                    return SYJ.DISABLED;
                case 7:
                    return SYJ.BLOCKED;
                case 8:
                    return SYJ.BACKGROUND;
                case 9:
                    return SYJ.DONE;
                case 10:
                    return SYJ.ARCHIVED;
                case 11:
                    return SYJ.BUSINESS;
                case 12:
                    return SYJ.MPLACE;
                case 13:
                    return SYJ.JOBS;
                case 14:
                    return SYJ.COMMUNITY;
                default:
                    return null;
            }
        }
        TIF.A00(abstractC30253EFc, c58942lE.A00);
        return null;
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s == 1) {
            SYJ syj = (SYJ) this.value_;
            abstractC30253EFc.A0w(syj == null ? 0 : syj.value);
        } else {
            if (s != 2) {
                throw C18O.A0V("Cannot write union with unknown field ", s);
            }
            C18Q.A0T(abstractC30253EFc, (Number) this.value_);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C56612SLn) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A01;
        }
        if (i == 2) {
            return A02;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
