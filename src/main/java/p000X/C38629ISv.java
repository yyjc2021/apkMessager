package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.ISv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38629ISv extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38629ISv() {
        super("NTComponentSwitchV2Component");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        String strA06;
        boolean z2;
        String str;
        Object[] objArr;
        IWR iwr = (IWR) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        String[] strArr = iwr.A00;
        Object[][] objArr2 = iwr.A01;
        Object objBLy = l02.BLy(53);
        List listAeZ = l02.AeZ(32);
        if (listAeZ.size() != strArr.length) {
            strArr = new String[listAeZ.size()];
            objArr2 = new String[listAeZ.size()][];
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, strArr, Integer.MIN_VALUE);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, objArr2, Process.WAIT_RESULT_STOPPED);
            }
        }
        L02 l02B0l = l02.B0l(48);
        loop0: for (int i = 0; i < objArr2.length; i++) {
            L02 l02A15 = AbstractC36435HSq.A15(listAeZ, i);
            if (l02A15.BGX() == 50749) {
                z = true;
                strA06 = null;
            } else {
                z = false;
                strA06 = L02.A06(l02A15);
                if (strA06 == null) {
                    strA06 = L02.A05(l02A15);
                } else {
                    z2 = true;
                    str = strArr[i];
                    if (str != null) {
                        strArr[i] = strA06;
                    } else {
                        Handler handler = C42033JuD.A00;
                        if (!AbstractC57752iI.A00(strA06, str)) {
                            int length = strArr.length;
                            strArr = new String[length];
                            strArr[i] = strA06;
                            objArr2 = new Object[length][];
                            if (c41681s6.A02 != null) {
                                AbstractC165617oR.A1M(c41681s6, strArr, Integer.MIN_VALUE);
                            }
                            if (c41681s6.A02 != null) {
                                AbstractC165617oR.A1M(c41681s6, objArr2, Process.WAIT_RESULT_STOPPED);
                            }
                        }
                    }
                    if (objArr2[i] == null && !z) {
                        if (z2) {
                            objArr = new Object[]{AbstractC41819JoC.A00(c118825ig, strA06)};
                        } else {
                            try {
                                JSONArray jSONArray = new JSONArray(strA06);
                                objArr = new Object[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    objArr[i2] = jSONArray.get(i2);
                                }
                            } catch (JSONException e) {
                                if (c118825ig != null) {
                                    AbstractC41934Js0.A00(c118825ig, e);
                                }
                                objArr = null;
                            }
                        }
                        objArr2[i] = objArr;
                    }
                    Object[] objArr3 = objArr2[i];
                    if (z) {
                        for (Object obj : objArr3) {
                            if (AbstractC41819JoC.A02(objBLy, obj)) {
                                l02B0l = l02A15.B0l(32);
                                break;
                            }
                        }
                    } else {
                        if (AbstractC41819JoC.A02(objBLy, objArr3)) {
                            l02B0l = l02A15.B0l(32);
                            break;
                        }
                    }
                }
            }
            z2 = false;
            str = strArr[i];
            if (str != null) {
            }
            if (objArr2[i] == null) {
                if (z2) {
                }
                objArr2[i] = objArr;
            }
            Object[] objArr32 = objArr2[i];
            if (z) {
            }
        }
        if (l02B0l == null) {
            return null;
        }
        AbstractC88894Cm abstractC88894CmA00 = C36597Ha8.A00(c41681s6, l02B0l, c118825ig);
        abstractC88894CmA00.A29(Integer.toString(l02B0l.Aeo()));
        return abstractC88894CmA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWR();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWR iwr = (IWR) abstractC64162vT;
        List listA09 = L02.A09(this.A01);
        String[] strArr = new String[listA09.size()];
        Object[][] objArr = new Object[listA09.size()][];
        iwr.A00 = strArr;
        iwr.A01 = objArr;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
