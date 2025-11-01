package p000X;

import android.os.Parcelable;
import android.util.SparseArray;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.0g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15820g0 implements InterfaceC15800fy {
    public AbstractC15500fO A00;
    public EnumC15550fT A01;
    public C15720fn A02;
    public Map A03;

    @Override // p000X.InterfaceC15800fy
    public void A6n(InterfaceC15540fS interfaceC15540fS, EnumC15550fT enumC15550fT) {
        C15830g1 c15830g1;
        synchronized (this) {
            Map map = this.A03;
            c15830g1 = (C15830g1) map.get(enumC15550fT);
            if (c15830g1 == null) {
                c15830g1 = new C15830g1();
                c15830g1.A01 = null;
                c15830g1.A00 = AnonymousClass001.A0u(2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(enumC15550fT, c15830g1);
            }
        }
        synchronized (c15830g1) {
            c15830g1.A01 = null;
            c15830g1.A00.add(interfaceC15540fS);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0194: INVOKE (r0 I:int) = (r4 I:X.0fO) VIRTUAL call: X.0fO.A01():int A[MD:():int (m)] (LINE:404), block:B:76:0x0192 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114 A[Catch: Exception -> 0x0191, TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121 A[Catch: Exception -> 0x0191, TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130 A[Catch: Exception -> 0x0191, PHI: r12
      0x0130: PHI (r12v6 X.0fh) = (r12v3 X.0fh), (r12v9 X.0fh) binds: [B:59:0x0112, B:43:0x00bb] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138 A[Catch: Exception -> 0x0191, TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148 A[Catch: Exception -> 0x0191, TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f A[Catch: Exception -> 0x0191, TryCatch #1 {Exception -> 0x0191, blocks: (B:10:0x001f, B:12:0x002d, B:13:0x0030, B:15:0x003d, B:17:0x004c, B:19:0x0050, B:21:0x0058, B:24:0x0062, B:25:0x0067, B:27:0x0073, B:28:0x0077, B:32:0x0083, B:34:0x008d, B:36:0x009f, B:37:0x00a4, B:74:0x0190, B:38:0x00ae, B:40:0x00b2, B:42:0x00b5, B:44:0x00bd, B:46:0x00d6, B:48:0x00dd, B:50:0x00e5, B:53:0x00ef, B:54:0x00f4, B:56:0x00fc, B:57:0x0108, B:64:0x0130, B:66:0x0138, B:61:0x0116, B:62:0x011e, B:63:0x0121, B:70:0x0148, B:72:0x0181, B:71:0x015f, B:68:0x0142, B:69:0x0145, B:45:0x00ce, B:58:0x010c, B:60:0x0114, B:73:0x0189), top: B:100:0x001f }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0fO, java.lang.Object] */
    @Override // p000X.InterfaceC15800fy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC15540fS[] AdP(Parcelable parcelable, AbstractC15500fO abstractC15500fO, C17830l5 c17830l5) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ?? A01;
        EnumC15550fT enumC15550fT;
        EnumC15660fh enumC15660fh;
        AbstractC15740fp abstractC15740fp;
        int length;
        int i;
        C09990Nr c09990Nr;
        Object[] objArr;
        String str;
        C15830g1 c15830g1;
        AnonymousClass066.A00(parcelable);
        C15720fn c15720fn = this.A02;
        if (parcelable == null) {
            enumC15550fT = EnumC15550fT.A0B;
        } else {
            try {
                Method method = c15720fn.A0A;
                AnonymousClass066.A00(method);
                Object objInvoke = method.invoke(parcelable, null);
                if (objInvoke == null) {
                    enumC15550fT = EnumC15550fT.A0B;
                } else {
                    Method method2 = c15720fn.A08;
                    AnonymousClass066.A00(method2);
                    Integer num = (Integer) method2.invoke(objInvoke, null);
                    if (num == null) {
                        throw new ClassCastException("null cannot be int");
                    }
                    int iIntValue = num.intValue();
                    C17140ji c17140ji = c15720fn.A04;
                    int i2 = EnumC15550fT.A00;
                    AnonymousClass066.A00(c17140ji);
                    SparseArray sparseArray = EnumC15660fh.A01;
                    if (sparseArray != null) {
                        enumC15660fh = (EnumC15660fh) sparseArray.get(iIntValue);
                        if (enumC15660fh == null) {
                            EnumC15550fT[] enumC15550fTArrValues = EnumC15550fT.values();
                            length = enumC15550fTArrValues.length;
                            i = 0;
                            while (true) {
                                if (i < length) {
                                    enumC15550fT = EnumC15550fT.A0B;
                                    break;
                                }
                                enumC15550fT = enumC15550fTArrValues[i];
                                if (enumC15660fh.equals(enumC15550fT.lifecycleState)) {
                                    break;
                                }
                                i++;
                            }
                        } else {
                            enumC15550fT = EnumC15550fT.A0B;
                        }
                        C15790fu c15790fu = c15720fn.A03;
                        AbstractC15780ft abstractC15780ft = AbstractC15780ft.$redex_init_class;
                        switch (enumC15550fT.ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 5:
                            case 6:
                            case 7:
                                C15760fr c15760fr = new C15760fr(enumC15550fT, c15790fu.A00, c15720fn, c15790fu.A01, ServerW3CShippingAddressConstants.DEFAULT, true);
                                ((AbstractC15740fp) c15760fr).A04 = parcelable;
                                ((AbstractC15740fp) c15760fr).A07 = objInvoke;
                                c15760fr.A08 = null;
                                c15760fr.A0A = false;
                                c15760fr.A09 = false;
                                c15760fr.A0B = false;
                                c15760fr.A05 = abstractC15500fO;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                abstractC15740fp = c15760fr;
                                c17830l5.A00 = abstractC15740fp;
                                c17830l5.A03 = true;
                                break;
                            case 4:
                                AbstractC15740fp c15770fs = new C15770fs(EnumC15550fT.A05, c15790fu.A00, c15720fn, c15790fu.A01, "Pause", true);
                                c15770fs.A04 = parcelable;
                                c15770fs.A07 = objInvoke;
                                abstractC15740fp = c15770fs;
                                c17830l5.A00 = abstractC15740fp;
                                c17830l5.A03 = true;
                                break;
                            default:
                                C15790fu.A02.A08("Do not know how to process the given client transaction state state %s", enumC15550fT);
                                enumC15550fT = EnumC15550fT.A0B;
                                break;
                        }
                    } else {
                        EnumC15660fh[] enumC15660fhArr = EnumC15660fh.A04;
                        if (enumC15660fhArr == null) {
                            EnumC15660fh[] enumC15660fhArrValues = EnumC15660fh.values();
                            int length2 = EnumC15660fh.A00;
                            if (length2 < 0) {
                                length2 = EnumC15660fh.values().length - 1;
                                AnonymousClass066.A05(length2 >= 0);
                                EnumC15660fh.A00 = length2;
                            }
                            enumC15660fhArr = new EnumC15660fh[length2];
                            EnumC15660fh enumC15660fh2 = EnumC15660fh.A0F;
                            EnumC15660fh enumC15660fh3 = enumC15660fhArrValues[0];
                            AnonymousClass066.A08(enumC15660fh2.equals(enumC15660fh3), "First item in AospActivityLifecycleItemInfo must be UNDEFINED. Got %s instead.", enumC15660fh3 != null ? enumC15660fh3.name() : "<null>");
                            for (int i3 = 0; i3 < length2; i3++) {
                                EnumC15660fh enumC15660fh4 = enumC15660fhArrValues[i3 + 1];
                                boolean zA1P = AnonymousClass001.A1P(i3, enumC15660fh4.expectedNum);
                                Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(enumC15660fh4.expectedNum)};
                                if (!zA1P) {
                                    throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("AospActivityLifecycleItemInfo: Index %d must equal expected lifecycle num %d", objArr2));
                                }
                                enumC15660fhArr[i3] = enumC15660fh4;
                            }
                            EnumC15660fh.A04 = enumC15660fhArr;
                        }
                        if (iIntValue < 0 || iIntValue >= enumC15660fhArr.length) {
                            c09990Nr = EnumC15660fh.A05;
                            objArr = new Object[]{num};
                            str = "This platform cannot find AospActivityLifecycleItemInfo with lifecycle num: %d";
                        } else {
                            enumC15660fh = enumC15660fhArr[iIntValue];
                            int iA00 = EnumC15660fh.A00(enumC15660fh, c17140ji);
                            if (iA00 != iIntValue) {
                                c09990Nr = EnumC15660fh.A05;
                                objArr = new Object[]{enumC15660fh.name(), num, Integer.valueOf(iA00)};
                                str = "This platform has different AospActivityLifecycleItemInfo val for %s (expected: %d actual: %d)";
                            }
                            EnumC15550fT[] enumC15550fTArrValues2 = EnumC15550fT.values();
                            length = enumC15550fTArrValues2.length;
                            i = 0;
                            while (true) {
                                if (i < length) {
                                }
                                i++;
                            }
                            C15790fu c15790fu2 = c15720fn.A03;
                            AbstractC15780ft abstractC15780ft2 = AbstractC15780ft.$redex_init_class;
                            switch (enumC15550fT.ordinal()) {
                            }
                        }
                        c09990Nr.A08(str, objArr);
                        sparseArray = EnumC15660fh.A01;
                        if (sparseArray == null) {
                            EnumC15660fh[] enumC15660fhArrValues2 = EnumC15660fh.values();
                            int length3 = EnumC15660fh.A00;
                            if (length3 < 0) {
                                length3 = EnumC15660fh.values().length - 1;
                                AnonymousClass066.A05(length3 >= 0);
                                EnumC15660fh.A00 = length3;
                            }
                            sparseArray = new SparseArray(length3);
                            int i4 = 0;
                            while (i4 < length3) {
                                i4++;
                                EnumC15660fh enumC15660fh5 = enumC15660fhArrValues2[i4];
                                sparseArray.put(EnumC15660fh.A00(enumC15660fh5, c17140ji), enumC15660fh5);
                            }
                            EnumC15660fh.A01 = sparseArray;
                            EnumC15660fh.A04 = null;
                        }
                        enumC15660fh = (EnumC15660fh) sparseArray.get(iIntValue);
                        if (enumC15660fh == null) {
                        }
                        C15790fu c15790fu22 = c15720fn.A03;
                        AbstractC15780ft abstractC15780ft22 = AbstractC15780ft.$redex_init_class;
                        switch (enumC15550fT.ordinal()) {
                        }
                    }
                }
            } catch (Exception e) {
                C15720fn.A0D.A0C(e, "For code val %d, could not get activity lifecycle state from the client transaction. Code: %s", Integer.valueOf(A01.A01()), A01);
                enumC15550fT = EnumC15550fT.A0B;
            }
        }
        if (!EnumC15550fT.A0B.equals(enumC15550fT)) {
            synchronized (this) {
                c15830g1 = (C15830g1) this.A03.get(enumC15550fT);
            }
            if (c15830g1 != null) {
                InterfaceC15540fS[] interfaceC15540fSArr = c15830g1.A01;
                if (interfaceC15540fSArr != null) {
                    return interfaceC15540fSArr;
                }
                synchronized (c15830g1) {
                    List list = c15830g1.A00;
                    int size = list.size();
                    if (size == 0) {
                        return null;
                    }
                    InterfaceC15540fS[] interfaceC15540fSArr2 = (InterfaceC15540fS[]) list.toArray(new InterfaceC15540fS[size]);
                    c15830g1.A01 = interfaceC15540fSArr2;
                    return interfaceC15540fSArr2;
                }
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC15800fy
    public AbstractC15500fO Af0() {
        return this.A00;
    }

    @Override // p000X.InterfaceC15800fy
    public EnumC15550fT Aw6() {
        return this.A01;
    }

    @Override // p000X.InterfaceC15800fy
    public boolean Bl3() {
        return true;
    }
}
