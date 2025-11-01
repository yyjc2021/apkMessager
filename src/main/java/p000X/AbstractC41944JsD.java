package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JsD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41944JsD {
    public static final ImmutableList A00;

    static {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.add((Object) new C82663sU(60L, Integer.valueOf(R.plurals._name_removed__res_0x7f1200de)));
        builderA0x.add((Object) new C82663sU(3600L, Integer.valueOf(R.plurals._name_removed__res_0x7f1200dd)));
        A00 = C1C4.A01(builderA0x);
    }

    public static final String A00(Context context, int i, boolean z, boolean z2) {
        String string;
        String strA0l;
        int i2;
        Object[] objArrA1Z;
        if (z) {
            long j = (int) (i / 60);
            int i3 = (int) (j / 60);
            int i4 = (int) (j % 60);
            if (i3 > 0) {
                Resources resources = context.getResources();
                if (i4 > 0) {
                    i2 = R.plurals._name_removed__res_0x7f120103;
                    objArrA1Z = AnonymousClass001.A1a(Integer.valueOf(i3), i4);
                } else {
                    i2 = R.plurals._name_removed__res_0x7f120102;
                    objArrA1Z = AnonymousClass001.A1Z(i3);
                }
                string = resources.getQuantityString(i2, i3, objArrA1Z);
            } else {
                string = context.getString(2132032914, AnonymousClass001.A1Z(i4));
            }
            C24750yX.A0C(string);
            if (!z2) {
                return string;
            }
            strA0l = AbstractC93744aC.A0l(context.getResources(), string, 2132032915);
        } else {
            strA0l = context.getResources().getString(2132030066);
        }
        C24750yX.A0C(strA0l);
        return strA0l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
    
        if (r1.equals(r0) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        r0 = 2132020724;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c3, code lost:
    
        r0 = r8.getString(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        p000X.C24750yX.A0C(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(Context context, List list) {
        String str;
        int iRound;
        Iterator it = list.iterator();
        int iRound2 = 0;
        boolean z = false;
        while (true) {
            String str2 = "";
            if (it.hasNext()) {
                KQE kqe = (KQE) it.next();
                C24750yX.A0F(kqe);
                String str3 = kqe.mPriceType;
                switch (str3.hashCode()) {
                    case -2051348563:
                        str = "ASK_FOR_PRICE";
                        break;
                    case -1770316208:
                        str = "VARIES";
                        break;
                    case -1605234389:
                        str = "NO_PRICE";
                        break;
                    case 2166380:
                        if (!str3.equals("FREE")) {
                            break;
                        }
                    case 81434961:
                        if (!str3.equals("VALUE")) {
                            break;
                        } else {
                            String str4 = kqe.mStructurePrice;
                            C24750yX.A0C(str4);
                            iRound = (int) Math.round(Double.parseDouble(str4));
                            iRound2 += iRound;
                        }
                    case 1782520814:
                        if (!str3.equals("MINIMUM")) {
                            break;
                        } else {
                            String str5 = kqe.mStructurePrice;
                            C24750yX.A0C(str5);
                            iRound2 += (int) Math.round(Double.parseDouble(str5));
                            z = true;
                        }
                    case 1999208305:
                        if (!str3.equals("CUSTOM")) {
                            break;
                        } else {
                            String str6 = kqe.mCustomPrice;
                            C24750yX.A0C(str6);
                            if (str6.length() == 0) {
                                break;
                            } else {
                                try {
                                    iRound = Integer.parseInt(str6);
                                    iRound2 += iRound;
                                } catch (NumberFormatException e) {
                                    AbstractC19000nL.A04("ServiceItemUtil", "Failed to parse custom price as integer", e);
                                    return "";
                                }
                            }
                        }
                }
            } else {
                if (!list.isEmpty() && list.get(0) != null) {
                    Object obj = list.get(0);
                    C24750yX.A0F(obj);
                    str2 = ((KQE) obj).mPriceSymbol;
                }
                if (iRound2 == 0) {
                    int i = 2132020722;
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    if (z) {
                        sbA0k.append(context.getString(2132020723));
                    }
                    sbA0k.append(str2);
                    String strA0f = C18O.A0f(context, AbstractC93734aB.A1A(sbA0k, iRound2), 2132032912);
                }
            }
        }
        return "";
    }

    public static final String A02(Context context, List list) {
        String strA0s = ((KQE) C18N.A0p(list)).mServiceTitle;
        C24750yX.A0C(strA0s);
        if (list.size() >= 2) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                strA0s = AbstractC165617oR.A0s(context, strA0s, ((KQE) list.get(i)).mServiceTitle, 2132020721);
            }
        }
        return strA0s;
    }
}
