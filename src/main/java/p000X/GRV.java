package p000X;

import android.util.Base64;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GRV {
    public final HRB A03;
    public final C273418w A02 = ECG.A0G();
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A01 = C18N.A0L();

    public GRV(HRB hrb) {
        this.A03 = hrb;
        synchronized (this) {
            HRB hrb2 = this.A03;
            try {
                if (A02()) {
                    A00();
                }
            } catch (Exception unused) {
                hrb2.CJi();
            }
        }
    }

    private final synchronized void A00() {
        HRB hrb = this.A03;
        if (hrb.AxH() != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(hrb.AxH());
                objectOutputStream.flush();
                byte[] bArrEncode = Base64.encode(byteArrayOutputStream.toByteArray(), 0);
                C24750yX.A0C(bArrEncode);
                String str = new String(bArrEncode, AnonymousClass062.A05);
                objectOutputStream.close();
                C48c c48cA0A = C273418w.A0A(this.A01);
                C28051Cd c28051CdB6p = hrb.B6p();
                C24750yX.A0F(c28051CdB6p);
                c48cA0A.CkF(c28051CdB6p, str);
                c48cA0A.commit();
            } catch (IOException e) {
                hrb.CTX(e);
                C48c c48cA0A2 = C273418w.A0A(this.A01);
                C28051Cd c28051CdB6p2 = hrb.B6p();
                C24750yX.A0F(c28051CdB6p2);
                c48cA0A2.Co4(c28051CdB6p2);
                c48cA0A2.commit();
            }
        }
    }

    private final synchronized boolean A01() {
        HRB hrb;
        LinkedHashMap linkedHashMapA10;
        hrb = this.A03;
        if (hrb.AxH() == null) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4A0I);
            C28051Cd c28051CdB6p = hrb.B6p();
            C24750yX.A0F(c28051CdB6p);
            String strBGH = fbSharedPreferencesA0R.BGH(c28051CdB6p);
            if (strBGH == null) {
                linkedHashMapA10 = C18N.A10();
            } else {
                try {
                    Object object = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(strBGH, 0))).readObject();
                    C24750yX.A0K(object, "null cannot be cast to non-null type java.util.LinkedHashMap<kotlin.String, java.io.Serializable>");
                    linkedHashMapA10 = (LinkedHashMap) object;
                } catch (Exception e) {
                    hrb.C00(e);
                    C48c c48cA0U = C18P.A0U(c0m4A0I);
                    C28051Cd c28051CdB6p2 = hrb.B6p();
                    C24750yX.A0F(c28051CdB6p2);
                    c48cA0U.Co4(c28051CdB6p2);
                    c48cA0U.commit();
                    linkedHashMapA10 = C18N.A10();
                }
            }
            hrb.D14(linkedHashMapA10);
        }
        return AnonymousClass001.A1S(hrb.AxH());
    }

    private final synchronized boolean A02() {
        HRB hrb = this.A03;
        if (A01()) {
            Map mapAxH = hrb.AxH();
            C24750yX.A0F(mapAxH);
            if (!mapAxH.isEmpty()) {
                Map mapAxH2 = hrb.AxH();
                C24750yX.A0F(mapAxH2);
                Iterator itA12 = AnonymousClass001.A12(mapAxH2);
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Serializable serializable = (Serializable) entryA13.getValue();
                int size = mapAxH2.size();
                int iAy0 = hrb.Ay0();
                if (size >= iAy0 || hrb.BJn(serializable) <= C273418w.A00(this.A00) - 21600000) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    while (true) {
                        if (mapAxH2.size() <= iAy0 && !hrb.BXb(serializable) && hrb.BJn(serializable) >= C273418w.A00(this.A00) - 1800000) {
                            break;
                        }
                        hrb.A6W(serializable, AnonymousClass001.A0j(entryA13), sbA0k);
                        itA12.remove();
                        if (!itA12.hasNext()) {
                            break;
                        }
                        entryA13 = AnonymousClass001.A13(itA12);
                        serializable = (Serializable) entryA13.getValue();
                    }
                    String string = sbA0k.toString();
                    if (string != null && !AbstractC18130li.A0Q(string)) {
                        C2R7 c2r7A0H = ECF.A0H(hrb.Amv());
                        c2r7A0H.A0E("log_map", string);
                        C35291fi c35291fiA08 = ECH.A08(this.A02);
                        if (EPN.A00 == null) {
                            synchronized (EPN.class) {
                                if (EPN.A00 == null) {
                                    EPN.A00 = new EPN(c35291fiA08);
                                }
                            }
                        }
                        EPN.A00.A03(c2r7A0H);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void A03(Object obj, Object obj2) {
        HRB hrb = this.A03;
        if (A01() && hrb.Cqf(obj, obj2)) {
            try {
                A02();
                A00();
            } catch (Exception unused) {
                hrb.BzJ();
            }
        }
    }
}
