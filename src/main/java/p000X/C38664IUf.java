package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38664IUf extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38664IUf() {
        super("NTToggleButtonComponent");
    }

    public static void A05(C41681s6 c41681s6, boolean z, boolean z2) {
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22352AkD.A0U(AbstractC36436HSr.A1b(Boolean.valueOf(z), z2), 0), "updateState:NTToggleButtonComponent.onUpdateState");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1336101728) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C112665Pu c112665Pu = (C112665Pu) obj;
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        MotionEvent motionEvent = c112665Pu.A00;
        View view = c112665Pu.A01;
        Object[] objArr = c89744Gn.A03;
        AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
        boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A05(c41681s6, true, zA1b);
        } else if (actionMasked == 1) {
            if (AbstractC41106JcF.A01(view, motionEvent)) {
                A05(c41681s6, false, !zA1b);
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                }
            } else {
                A05(c41681s6, false, zA1b);
            }
        } else if (actionMasked == 3) {
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        InterfaceC44453Kwv interfaceC44453KwvA06;
        IWT iwt = (IWT) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean z = iwt.A00;
        boolean z2 = iwt.A01;
        L02 l02B0l = l02.B0l(z2 ? 56 : 72);
        AbstractC41993JtO abstractC41993JtOA04 = l02B0l != null ? C36597Ha8.A04(l02B0l, c118825ig) : null;
        float fAp7 = l02.Ap7(65, 13.0f);
        boolean z3 = l02.getBoolean(62, true);
        String string = l02.getString(70);
        String string2 = l02.getString(76);
        String string3 = l02.getString(78);
        String string4 = l02.getString(59);
        int iAf3 = l02.Af3(c118825ig, 79, 107, c118825ig.A05 ? -1 : -16777216);
        int iAf32 = l02.Af3(c118825ig, 77, 106, iAf3);
        int i = iAf3;
        if (z2) {
            i = iAf32;
        }
        int iAf33 = l02.Af3(c118825ig, 71, 105, i);
        int i2 = iAf3;
        if (z2) {
            i2 = iAf32;
        }
        int iAf34 = l02.Af3(c118825ig, 61, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, i2);
        if (!z3) {
            if (!z2) {
                string2 = string3;
            }
            String[] strArr = {string4, string2, string3};
            int i3 = 0;
            while (true) {
                str = strArr[i3];
                if (str != null) {
                    break;
                }
                i3++;
                if (i3 >= 3) {
                    str = "";
                    break;
                }
            }
            int[] iArr = {57, z2 ? 74 : 55, 55};
            int i4 = 0;
            while (true) {
                L02 l02B0l2 = l02.B0l(iArr[i4]);
                if (l02B0l2 != null) {
                    interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l2, c118825ig);
                    break;
                }
                i4++;
                if (i4 >= 3) {
                    interfaceC44453KwvA06 = null;
                    break;
                }
            }
            iAf3 = iAf34;
        } else if (z) {
            if (!z2) {
                string2 = string3;
            }
            String[] strArr2 = {string, string2, string3};
            int i5 = 0;
            while (true) {
                str = strArr2[i5];
                if (str != null) {
                    break;
                }
                i5++;
                if (i5 >= 3) {
                    str = "";
                    break;
                }
            }
            int[] iArr2 = {68, z2 ? 74 : 55, 55};
            int i6 = 0;
            while (true) {
                L02 l02B0l3 = l02.B0l(iArr2[i6]);
                if (l02B0l3 != null) {
                    interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l3, c118825ig);
                    break;
                }
                i6++;
                if (i6 >= 3) {
                    interfaceC44453KwvA06 = null;
                    break;
                }
            }
            iAf3 = iAf33;
        } else if (z2) {
            String[] strArr3 = {string2, string3};
            int i7 = 0;
            while (true) {
                str = strArr3[i7];
                if (str != null) {
                    break;
                }
                i7++;
                if (i7 >= 2) {
                    str = "";
                    break;
                }
            }
            int[] iArr3 = {74, 55};
            int i8 = 0;
            while (true) {
                L02 l02B0l4 = l02.B0l(iArr3[i8]);
                if (l02B0l4 != null) {
                    interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l4, c118825ig);
                    break;
                }
                i8++;
                if (i8 >= 2) {
                    interfaceC44453KwvA06 = null;
                    break;
                }
            }
            iAf3 = iAf32;
        } else {
            str = new String[]{string3}[0];
            if (str == null) {
                str = "";
            }
            L02 l02B0l5 = l02.B0l(55);
            interfaceC44453KwvA06 = l02B0l5 != null ? C36597Ha8.A06(l02B0l5, c118825ig) : null;
        }
        IS1 is1 = new IS1();
        C38335IHk c38335IHk = new C38335IHk(is1, c41681s6, 0, 0);
        c38335IHk.A03 = new String[]{"buttonText", "buttonTextColor", "buttonTextSize"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c38335IHk.A02 = bitSetA1D;
        c38335IHk.A01 = is1;
        c38335IHk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        is1.A02 = str;
        bitSetA1D.set(0);
        is1.A01 = ((AbstractC88894Cm) c38335IHk).A02.A02(fAp7);
        BitSet bitSet = c38335IHk.A02;
        bitSet.set(2);
        c38335IHk.A01.A00 = iAf3;
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, c38335IHk.A03, 3);
        c38335IHk.A0D();
        C38333IHi c38333IHiA00 = AbstractC41106JcF.A00(c38335IHk.A01, c41681s6, interfaceC44453KwvA06, z3);
        if (z3) {
            c38333IHiA00.A1i(c41681s6.A0G(C38664IUf.class, "NTToggleButtonComponent", AbstractC36436HSr.A1b(abstractC41993JtOA04, z2), -1336101728));
        }
        c38333IHiA00.A28("android.widget.ToggleButton");
        return c38333IHiA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWT();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWT iwt = (IWT) abstractC64162vT;
        Boolean boolValueOf = Boolean.valueOf(this.A01.getBoolean(73, false));
        iwt.A00 = false;
        iwt.A01 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
