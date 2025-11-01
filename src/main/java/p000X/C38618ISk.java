package p000X;

import android.graphics.drawable.Drawable;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* renamed from: X.ISk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38618ISk extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38618ISk() {
        super("FigNTButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) AbstractC22354AkF.A0v(c89744Gn);
            if (abstractC41993JtO != null) {
                abstractC41993JtO.A06();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int i2;
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, l02, c118825ig);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 53);
        String string = l02.getString(54);
        if (string == null || string.length() == 0) {
            throw AnonymousClass001.A0L("The button style was not specified");
        }
        switch (string.hashCode()) {
            case -1607815396:
                if (string.equals("FLAT_PRIMARY")) {
                    i = 1024;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            case -1011445051:
                if (string.equals("OUTLINE_PRIMARY")) {
                    i = 4096;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            case -311440009:
                if (string.equals("OUTLINE_SECONDARY")) {
                    i = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            case 1618520492:
                if (string.equals("OUTLINE_WHITE")) {
                    i = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            case 2073796962:
                if (string.equals("FILLED")) {
                    i = 256;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            case 2102276110:
                if (string.equals("FLAT_SECONDARY")) {
                    i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
            default:
                throw AbstractC10760Rg.A04("Unsupported button style = ", string);
        }
        String string2 = l02.getString(58);
        if (string2 == null || string2.length() == 0) {
            throw AnonymousClass001.A0L("The button size was not specified");
        }
        int iHashCode = string2.hashCode();
        if (iHashCode == -2024701067) {
            if (string2.equals("MEDIUM")) {
                i2 = 2;
                int i3 = i2 | i;
                String string3 = l02.getString(57);
                boolean z = l02.getBoolean(55, true);
                Drawable drawableA00 = AbstractC40405JCw.A00(c41681s6, l02, c118825ig, 56);
                String strA03 = L02.A03(l02);
                IJV ijvA05 = IVE.A05(c41681s6);
                IVE ive = ijvA05.A00;
                ive.A02 = fbUserSession;
                BitSet bitSet = ijvA05.A02;
                bitSet.set(0);
                ive.A00 = i3;
                bitSet.set(1);
                ive.A04 = string3;
                ive.A01 = drawableA00;
                ijvA05.A2M(z);
                if (abstractC41993JtOA05 == null) {
                }
                ijvA05.A27(strA03);
                ijvA05.A00.A03 = z ? c41681s6.A0F(C38618ISk.class, "FigNTButtonComponent", new Object[]{abstractC41993JtOA05}) : null;
                AbstractC88894Cm.A00(ijvA05.A02, ijvA05.A03);
                ijvA05.A0D();
                IVE ive2 = ijvA05.A00;
                C24750yX.A0C(ive2);
                return ive2;
            }
            throw AbstractC10760Rg.A04("Unsupported button size = ", string2);
        }
        if (iHashCode == 72205083) {
            if (string2.equals("LARGE")) {
                i2 = 4;
                int i32 = i2 | i;
                String string32 = l02.getString(57);
                boolean z2 = l02.getBoolean(55, true);
                Drawable drawableA002 = AbstractC40405JCw.A00(c41681s6, l02, c118825ig, 56);
                String strA032 = L02.A03(l02);
                IJV ijvA052 = IVE.A05(c41681s6);
                IVE ive3 = ijvA052.A00;
                ive3.A02 = fbUserSession;
                BitSet bitSet2 = ijvA052.A02;
                bitSet2.set(0);
                ive3.A00 = i32;
                bitSet2.set(1);
                ive3.A04 = string32;
                ive3.A01 = drawableA002;
                ijvA052.A2M(z2);
                if (abstractC41993JtOA05 == null) {
                }
                ijvA052.A27(strA032);
                ijvA052.A00.A03 = z2 ? c41681s6.A0F(C38618ISk.class, "FigNTButtonComponent", new Object[]{abstractC41993JtOA05}) : null;
                AbstractC88894Cm.A00(ijvA052.A02, ijvA052.A03);
                ijvA052.A0D();
                IVE ive22 = ijvA052.A00;
                C24750yX.A0C(ive22);
                return ive22;
            }
            throw AbstractC10760Rg.A04("Unsupported button size = ", string2);
        }
        if (iHashCode == 79011047 && string2.equals("SMALL")) {
            i2 = 1;
            int i322 = i2 | i;
            String string322 = l02.getString(57);
            boolean z22 = l02.getBoolean(55, true);
            Drawable drawableA0022 = AbstractC40405JCw.A00(c41681s6, l02, c118825ig, 56);
            String strA0322 = L02.A03(l02);
            IJV ijvA0522 = IVE.A05(c41681s6);
            IVE ive32 = ijvA0522.A00;
            ive32.A02 = fbUserSession;
            BitSet bitSet22 = ijvA0522.A02;
            bitSet22.set(0);
            ive32.A00 = i322;
            bitSet22.set(1);
            ive32.A04 = string322;
            ive32.A01 = drawableA0022;
            ijvA0522.A2M(z22);
            if (abstractC41993JtOA05 == null) {
                strA0322 = null;
            }
            ijvA0522.A27(strA0322);
            ijvA0522.A00.A03 = z22 ? c41681s6.A0F(C38618ISk.class, "FigNTButtonComponent", new Object[]{abstractC41993JtOA05}) : null;
            AbstractC88894Cm.A00(ijvA0522.A02, ijvA0522.A03);
            ijvA0522.A0D();
            IVE ive222 = ijvA0522.A00;
            C24750yX.A0C(ive222);
            return ive222;
        }
        throw AbstractC10760Rg.A04("Unsupported button size = ", string2);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
