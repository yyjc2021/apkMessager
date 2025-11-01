package p000X;

import android.content.res.Resources;
import com.facebook.litho.ComponentTree;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TLN {
    public C58342TAq A00;
    public C58424TEs A01;
    public C27575Cxt A02;
    public E98 A03;
    public E98 A04;
    public C6Z0 A05;
    public SHS A06;
    public TBH A07;
    public TGP A08;
    public C0K4 A09;
    public boolean A0A;
    public boolean A0B;

    public static final float A00(TLN tln) {
        C22560Anf c22560AnfA00;
        ComponentTree componentTree;
        C41681s6 c41681s6;
        Number number;
        C27575Cxt c27575Cxt = tln.A02;
        if (c27575Cxt == null || (c22560AnfA00 = TRr.A00(c27575Cxt.A00)) == null || (componentTree = c22560AnfA00.A1X().A00) == null || (c41681s6 = componentTree.A0V) == null) {
            return 0.0f;
        }
        C27787D4e c27787D4e = c22560AnfA00.A0C;
        if (c22560AnfA00.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C273418w.A0G(c27787D4e.A00);
        C57162hE c57162hE = c27787D4e.A01;
        C24750yX.A0G(c57162hE, 1);
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 750631449, c57162hE);
        float fFloatValue = (eventTrigger == null || (number = (Number) eventTrigger.A00(new C57563Squ(), new Object[0])) == null) ? 0.0f : number.floatValue();
        int iOrdinal = c27787D4e.A03.ordinal();
        if (iOrdinal == 0) {
            return fFloatValue;
        }
        if (iOrdinal != 1) {
            throw C18N.A16();
        }
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        return fFloatValue - c27787D4e.A02(resources);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC56753SUn A01(TLN tln, float f) {
        boolean zContains;
        EnumC56753SUn enumC56753SUn;
        Set setBHx = ((C4ZV) tln.A09.getValue()).BHx();
        C24750yX.A0G(setBHx, 1);
        if (f > 0.0f) {
            enumC56753SUn = EnumC56753SUn.A02;
        } else {
            if (f >= 0.0f) {
                zContains = false;
                if (zContains) {
                    return null;
                }
                if (f > 0.0f) {
                    return EnumC56753SUn.A02;
                }
                if (f < 0.0f) {
                    return EnumC56753SUn.A03;
                }
                return null;
            }
            enumC56753SUn = EnumC56753SUn.A03;
        }
        zContains = setBHx.contains(enumC56753SUn);
        if (zContains) {
        }
    }
}
