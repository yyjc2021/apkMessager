package p000X;

import android.util.Base64;
import com.google.common.collect.ImmutableList;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.S0h */
/* loaded from: classes11.dex */
public final class C56313S0h {
    public final /* synthetic */ C42Y A00;
    public final /* synthetic */ InterfaceC60124U9c A01;
    public final /* synthetic */ byte[] A02;

    public C56313S0h(C42Y c42y, InterfaceC60124U9c interfaceC60124U9c, byte[] bArr) {
        this.A00 = c42y;
        this.A02 = bArr;
        this.A01 = interfaceC60124U9c;
    }

    public void A00(C57190SiM c57190SiM) throws C56843SYg {
        C57264Sjx c57264Sjx;
        C4T1 c4t1A00;
        C42Y c42y = this.A00;
        byte[] bArr = this.A02;
        InterfaceC60124U9c interfaceC60124U9c = this.A01;
        try {
            int i = c57190SiM.A00;
            String str = c57190SiM.A05;
            synchronized (c42y) {
                System.currentTimeMillis();
                AbstractC56250Ryz abstractC56250Ryz = c42y.A02;
                synchronized (abstractC56250Ryz) {
                    C24750yX.A0G(str, 0);
                    c57264Sjx = null;
                    try {
                        Map map = (Map) AbstractC56250Ryz.A01(abstractC56250Ryz).get(str);
                        if (map != null) {
                            Iterator itA0u = C18O.A0u(map);
                            C57264Sjx c57264Sjx2 = null;
                            while (itA0u.hasNext()) {
                                C57264Sjx c57264Sjx3 = (C57264Sjx) itA0u.next();
                                if (c57264Sjx3.A00() && (c57264Sjx2 == null || c57264Sjx2.A01 > c57264Sjx3.A01)) {
                                    c57264Sjx2 = c57264Sjx3;
                                }
                            }
                            c57264Sjx = c57264Sjx2;
                        }
                    } catch (IllegalArgumentException unused) {
                        abstractC56250Ryz.A05();
                    } catch (JSONException unused2) {
                        abstractC56250Ryz.A05();
                    }
                }
                c4t1A00 = C42Y.A00(c42y, c57264Sjx, bArr, i);
                if (c57264Sjx != null) {
                    boolean zA00 = c57264Sjx.A00();
                    AbstractC56250Ryz abstractC56250Ryz2 = c42y.A02;
                    if (zA00) {
                        abstractC56250Ryz2.A08(Arrays.asList(c57264Sjx));
                    } else {
                        abstractC56250Ryz2.A06(c57264Sjx);
                    }
                }
                System.currentTimeMillis();
            }
            if (c4t1A00 != null) {
                interfaceC60124U9c.CXw(c4t1A00);
                return;
            }
            int i2 = c57190SiM.A01;
            TD0 td0 = new TD0(c42y, interfaceC60124U9c, c57190SiM, bArr);
            System.currentTimeMillis();
            if (i2 <= 0) {
                td0.A01.onFailure(new C56842SYf(AbstractC10760Rg.A0V("Invalid number of tokens requested: ", i2)));
                return;
            }
            try {
                UAY uay = c42y.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                SecureRandom secureRandom = new SecureRandom();
                int curveBytes = uay.getCurveBytes();
                int i3 = 0;
                do {
                    byte[] bArr2 = new byte[curveBytes];
                    secureRandom.nextBytes(bArr2);
                    byte[] bArr3 = new byte[curveBytes];
                    byte[] bArr4 = new byte[curveBytes];
                    int iBlind = uay.blind(bArr2, bArr3, bArr4);
                    if (iBlind != 0) {
                        throw new C56843SYg(AbstractC10760Rg.A0V("VOPRF blind(...) returned error code: ", iBlind));
                    }
                    C57141Sgt c57141Sgt = new C57141Sgt();
                    c57141Sgt.A02 = bArr2;
                    c57141Sgt.A01 = bArr4;
                    c57141Sgt.A00 = bArr3;
                    arrayListA0u.add(c57141Sgt);
                    i3++;
                } while (i3 < i2);
                int size = arrayListA0u.size();
                byte[][] bArr5 = new byte[size][];
                for (int i4 = 0; i4 < arrayListA0u.size(); i4++) {
                    byte[] bArr6 = ((C57141Sgt) arrayListA0u.get(i4)).A00;
                    bArr5[i4] = Arrays.copyOf(bArr6, bArr6.length);
                }
                C42X c42x = c42y.A01;
                TD1 td1 = new TD1(td0, c42y, c57190SiM, arrayListA0u);
                AbstractC57295Ski abstractC57295Ski = c42x.A00.A01;
                ImmutableList.Builder builder = new ImmutableList.Builder();
                for (int i5 = 0; i5 < size; i5++) {
                    String strEncodeToString = Base64.encodeToString(bArr5[i5], 8);
                    if (strEncodeToString != null) {
                        builder.add((Object) AbstractC18140lj.A0Y(strEncodeToString, "\n", ""));
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                C58371TBx c58371TBx = new C58371TBx(td1, abstractC57295Ski);
                AbstractC56249Ryy abstractC56249Ryy = (AbstractC56249Ryy) abstractC57295Ski;
                abstractC56249Ryy.A00.ASc(new C58923Tf3(c58371TBx, 8), new C58925Tf7(abstractC56249Ryy, c58371TBx, 7), abstractC56249Ryy.A03(c57190SiM, immutableListA01), abstractC56249Ryy.A01);
            } catch (C56843SYg e) {
                td0.A01.onFailure(e);
            }
        } catch (C56842SYf | C56843SYg | IllegalStateException | InvalidKeyException | NoSuchAlgorithmException e2) {
            interfaceC60124U9c.onFailure(e2);
        }
    }
}
