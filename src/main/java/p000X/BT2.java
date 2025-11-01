package p000X;

import com.facebook.presence.note.presentation.models.NotePresentation;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class BT2 extends C0JW {

    /* renamed from: $t */
    public final int f1099$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public BT2(int i) {
        this.f1099$t = i;
        this.f1099$t = 2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.f1099$t = 2;
        this.A00 = 0L;
        this.A02 = arrayListA0t;
        this.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BT2 bt2;
        Object obj2;
        Object obj3;
        switch (this.f1099$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT2)) {
                    return false;
                }
                bt2 = (BT2) obj;
                if (bt2.f1099$t != 0 || this.A00 != bt2.A00 || this.A01 != bt2.A01) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = bt2.A02;
                return C24750yX.areEqual(obj2, obj3);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT2)) {
                    return false;
                }
                bt2 = (BT2) obj;
                if (bt2.f1099$t != 1 || this.A00 != bt2.A00 || !C24750yX.areEqual(this.A01, bt2.A01)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = bt2.A02;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT2)) {
                    return false;
                }
                BT2 bt22 = (BT2) obj;
                if (bt22.f1099$t != 2 || this.A00 != bt22.A00 || !C24750yX.areEqual(this.A02, bt22.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bt22.A01;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        Object obj;
        int iA032;
        Object obj2;
        switch (this.f1099$t) {
            case 0:
                iA03 = AbstractC22358AkJ.A03(this.A00);
                obj = this.A01;
                iA032 = AnonymousClass002.A03(obj, iA03);
                obj2 = this.A02;
                return iA032 + iHashCode;
            case 1:
                iA03 = AbstractC22358AkJ.A03(this.A00);
                obj = this.A01;
                iA032 = AnonymousClass002.A03(obj, iA03);
                obj2 = this.A02;
                return iA032 + iHashCode;
            case 2:
                iA032 = AnonymousClass002.A03(this.A02, AbstractC22358AkJ.A03(this.A00));
                obj2 = this.A01;
                int iHashCode = obj2 == null ? 0 : obj2.hashCode();
                return iA032 + iHashCode;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        switch (this.f1099$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("promptType: ");
                sbA0k.append(this.A01);
                sbA0k.append(" createdAt: ");
                sbA0k.append(this.A00);
                sbA0k.append(" updatedFields: ");
                sbA0k.append(this.A02);
                break;
            case 1:
            default:
                return super.toString();
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("PlayerStatus(currentRetryCount=");
                sbA0k.append(this.A00);
                sbA0k.append(", playerErrors=");
                sbA0k.append(this.A02);
                sbA0k.append(", currentMediaComposition=");
                sbA0k.append(this.A01);
                sbA0k.append(')');
                break;
        }
        return sbA0k.toString();
    }

    public BT2(C54044Qmv c54044Qmv, int i) {
        this.f1099$t = 2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        c54044Qmv = (i & 4) != 0 ? null : c54044Qmv;
        this.f1099$t = 2;
        this.A00 = 0L;
        this.A02 = arrayListA0t;
        this.A01 = c54044Qmv;
    }

    public BT2(MFY mfy, List list, long j) {
        this.f1099$t = 0;
        C24750yX.A0J(mfy, list);
        this.A00 = j;
        this.A01 = mfy;
        this.A02 = list;
    }

    public BT2(NotePresentation notePresentation, List list, long j) {
        this.f1099$t = 1;
        this.A00 = j;
        this.A01 = notePresentation;
        this.A02 = list;
    }
}
