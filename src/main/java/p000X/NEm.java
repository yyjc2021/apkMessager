package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequest;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequestItem;
import libraries.access.src.main.base.common.FXDeviceItem;

/* loaded from: classes9.dex */
public final class NEm {
    public final C273418w A00;
    public final C273418w A01;

    public NEm(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x00c6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList A00(Object obj, FXAccessLibraryDeviceRequest fXAccessLibraryDeviceRequest) {
        String strA0j;
        Long lValueOf;
        ArrayList<AbstractC1518778s> arrayListA0t;
        String str;
        Integer num;
        ArrayList arrayListA0t2;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(obj);
        if (obj instanceof Context) {
            Context context = (Context) obj;
            AbstractC93754aD.A14(context);
            for (FXAccessLibraryDeviceRequestItem fXAccessLibraryDeviceRequestItem : fXAccessLibraryDeviceRequest.A00) {
                EnumC1081956b enumC1081956b = fXAccessLibraryDeviceRequestItem.A01;
                EnumC1081956b enumC1081956b2 = EnumC1081956b.A03;
                if (enumC1081956b == enumC1081956b2) {
                    MHI mhi = fXAccessLibraryDeviceRequestItem.A02;
                    if (mhi == MHI.A03) {
                        strA0j = ((C59362mL) C273418w.A0D(this.A00)).A02();
                        if (strA0j == null) {
                            strA0j = "";
                        }
                        lValueOf = null;
                    } else {
                        C0M4 c0m4 = this.A01.A00;
                        strA0j = AbstractC44810L6p.A0j((C30851Pw) c0m4.get());
                        lValueOf = Long.valueOf(C30851Pw.A00((C30851Pw) c0m4.get()).A00);
                    }
                    arrayListA19.add(new FXDeviceItem(lValueOf, strA0j, enumC1081956b2, mhi));
                } else {
                    C56t c56t = new C56t(new C1082556j());
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    C56Y c56yA03 = AbstractC1081856a.A03(fXAccessLibraryDeviceRequestItem.A01);
                    if (c56yA03 != null) {
                        MHI mhi2 = fXAccessLibraryDeviceRequestItem.A02;
                        String strA0e = C18O.A0e();
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        C24750yX.A0G(mhi2, 1);
                        if (mhi2 == MHI.A03) {
                            List list = AbstractC1082856m.A02;
                            arrayListA0t = AnonymousClass001.A0t();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC1518778s.A00(c56yA03, arrayListA0t, it);
                            }
                        } else {
                            List list2 = AbstractC1082856m.A01;
                            arrayListA0t = AnonymousClass001.A0t();
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                AbstractC1518778s.A00(c56yA03, arrayListA0t, it2);
                            }
                        }
                        for (AbstractC1518778s abstractC1518778s : arrayListA0t) {
                            String string = Integer.toString(c56t.A01.incrementAndGet());
                            Integer num2 = C0RG.A00;
                            String strA01 = C56t.A01(context, mhi2, num2, string, strA0e, abstractC1518778s, c56t);
                            if (strA01 != null) {
                                L9J l9j = c56t.A04;
                                String strName = c56yA03.name();
                                String str2 = mhi2.prefPrefix;
                                HashMap mapA03 = l9j.A03("provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", strA0e);
                                if (strName != null && !strName.isEmpty() && str2 != null && !str2.isEmpty()) {
                                    L9J.A01(EnumC46662MKo.A03, C0RG.A01, strName, null, str2, null, AbstractC44811L6q.A0g("waterfall_id", mapA03), mapA03, l9j);
                                }
                                try {
                                    ContentProviderClient contentProviderClientA00 = C56t.A00(context, mhi2, num2, strA01, "", string, strA0e, abstractC1518778s, c56t);
                                    if (contentProviderClientA00 != null) {
                                        try {
                                            C24750yX.A0G(abstractC1518778s, 1);
                                            C24750yX.A0G(strA0e, 4);
                                            C24750yX.A0G(string, 5);
                                            Cursor cursorA00 = C1082756l.A00(contentProviderClientA00, mhi2, strA0e, string, abstractC1518778s);
                                            if (cursorA00 != null) {
                                                arrayListA0t2 = AnonymousClass001.A0t();
                                                C56Y c56y = abstractC1518778s.A04;
                                                OYY oyy = (OYY) AbstractC47553MkJ.A00.get(c56y);
                                                if (oyy == null) {
                                                    throw new OK8(AnonymousClass001.A0Z(c56y, AbstractC93724aA.A00(242), AnonymousClass001.A0k()));
                                                }
                                                while (cursorA00.moveToNext()) {
                                                    try {
                                                        FXDeviceItem fXDeviceItemDFk = oyy.DFk(cursorA00, mhi2, c56y);
                                                        if (fXDeviceItemDFk != null) {
                                                            arrayListA0t2.add(fXDeviceItemDFk);
                                                        }
                                                    } catch (OK8 unused) {
                                                        cursorA00.close();
                                                    } catch (Throwable th) {
                                                        cursorA00.close();
                                                        throw th;
                                                    }
                                                }
                                                cursorA00.close();
                                                arrayListA0t4 = arrayListA0t2;
                                            }
                                            arrayListA0t2 = AnonymousClass001.A0t();
                                            arrayListA0t4 = arrayListA0t2;
                                        } catch (Throwable th2) {
                                            if (contentProviderClientA00 != null) {
                                                try {
                                                    contentProviderClientA00.release();
                                                } catch (Throwable th3) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                }
                                            }
                                            throw th2;
                                        }
                                    }
                                    String str3 = mhi2.prefPrefix;
                                    if (arrayListA0t4.isEmpty()) {
                                        Integer num3 = C0RG.A0N;
                                        HashMap mapA032 = l9j.A03("provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", strA0e);
                                        if (strName != null && !strName.isEmpty() && str3 != null && !str3.isEmpty()) {
                                            L9J.A01(EnumC46662MKo.A01, C0RG.A01, strName, null, str3, LGR.A00(num3), AbstractC44811L6q.A0g("waterfall_id", mapA032), mapA032, l9j);
                                        }
                                    } else {
                                        HashMap mapA033 = l9j.A03("provider_version", strA01, "caller_package_name", context.getPackageName(), "instance_key", string, "waterfall_id", strA0e);
                                        if (strName != null && !strName.isEmpty() && str3 != null && !str3.isEmpty()) {
                                            L9J.A01(EnumC46662MKo.A04, C0RG.A01, strName, null, str3, null, AbstractC44811L6q.A0g("waterfall_id", mapA033), mapA033, l9j);
                                        }
                                    }
                                    if (contentProviderClientA00 != null) {
                                        contentProviderClientA00.release();
                                    }
                                } catch (OK8 e) {
                                    e = e;
                                    str = mhi2.prefPrefix;
                                    num = C0RG.A1O;
                                    HashMap mapA034 = l9j.A03("failure_reason", e.getMessage(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e);
                                    if (strName == null && !strName.isEmpty() && str != null && !str.isEmpty()) {
                                        L9J.A01(EnumC46662MKo.A02, C0RG.A01, strName, null, str, LGR.A00(num), AbstractC44811L6q.A0g("waterfall_id", mapA034), mapA034, l9j);
                                    }
                                } catch (RemoteException e2) {
                                    e = e2;
                                    str = mhi2.prefPrefix;
                                    num = C0RG.A1G;
                                    HashMap mapA0342 = l9j.A03("failure_reason", e.getMessage(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e);
                                    if (strName == null) {
                                    }
                                } catch (SecurityException e3) {
                                    e = e3;
                                    str = mhi2.prefPrefix;
                                    num = C0RG.A15;
                                    HashMap mapA03422 = l9j.A03("failure_reason", e.getMessage(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e);
                                    if (strName == null) {
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    str = mhi2.prefPrefix;
                                    num = C0RG.A05;
                                    HashMap mapA034222 = l9j.A03("failure_reason", e.getMessage(), "provider_version", strA01, "instance_key", string, "waterfall_id", strA0e);
                                    if (strName == null) {
                                    }
                                }
                            }
                        }
                        arrayListA0t3.addAll(Collections.unmodifiableList(arrayListA0t4));
                    }
                    arrayListA19.addAll(arrayListA0t3);
                }
            }
        }
        return arrayListA19;
    }

    public NEm() {
        this.A01 = AbstractC22354AkF.A0M();
        this.A00 = C273518x.A00(67732);
    }
}
