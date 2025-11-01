package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.github.mikephil.charting.data.Entry;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes11.dex */
public final class SQd extends SQe implements InterfaceC60202UDh {
    public C56368S3n A00;
    public MigColorScheme A01;
    public ArrayList A02;

    public static final void A00(SQd sQd, ArrayList arrayList, float f) {
        InterfaceC60133U9x interfaceC60133U9x;
        if (arrayList.isEmpty()) {
            ((AbstractC56362S3g) sQd).A09 = null;
            sQd.A0L = false;
            sQd.A0N = null;
            ((AbstractC56362S3g) sQd).A0C.A03 = null;
            sQd.invalidate();
            ((AbstractC56362S3g) sQd).A0G = sQd.getContext().getString(2132018376);
            MigColorScheme migColorScheme = sQd.A01;
            ((AbstractC56362S3g) sQd).A03.setColor(migColorScheme != null ? migColorScheme.BCT() : -12303292);
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            List listA0k = AbstractC12100Xa.A0k(arrayList);
            int size = listA0k.size();
            for (int i = 0; i < size; i++) {
                String str = (String) ((C03R) listA0k.get(i)).first;
                C24750yX.A0G(str, 0);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(617), Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                float fA04 = AbstractC22356AkH.A04((C03R) listA0k.get(i));
                Entry entry = new Entry();
                entry.A02 = null;
                entry.A01 = fA04;
                entry.A00 = (AbstractC93734aB.A07(simpleDateFormat.parse(str) != null ? r0.getTime() : 0L) + 1) * 1.0f;
                arrayListA0t.add(entry);
            }
            SQn sQn = new SQn();
            ((AbstractC59358Tmu) sQn).A03 = null;
            ((SQl) sQn).A02 = -3.4028235E38f;
            ((SQl) sQn).A03 = Float.MAX_VALUE;
            ((SQl) sQn).A00 = -3.4028235E38f;
            ((SQl) sQn).A01 = Float.MAX_VALUE;
            ((SQl) sQn).A04 = arrayListA0t;
            if (!arrayListA0t.isEmpty()) {
                ((SQl) sQn).A02 = -3.4028235E38f;
                ((SQl) sQn).A03 = Float.MAX_VALUE;
                ((SQl) sQn).A00 = -3.4028235E38f;
                ((SQl) sQn).A01 = Float.MAX_VALUE;
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    Entry entry2 = (Entry) it.next();
                    if (entry2 != null) {
                        float f2 = entry2.A00;
                        if (f2 < ((SQl) sQn).A01) {
                            ((SQl) sQn).A01 = f2;
                        }
                        if (f2 > ((SQl) sQn).A00) {
                            ((SQl) sQn).A00 = f2;
                        }
                        float f3 = entry2.A01;
                        if (f3 < ((SQl) sQn).A03) {
                            ((SQl) sQn).A03 = f3;
                        }
                        if (f3 > ((SQl) sQn).A02) {
                            ((SQl) sQn).A02 = f3;
                        }
                    }
                }
            }
            ((SQo) sQn).A00 = Color.rgb(255, 187, 115);
            ((SQk) sQn).A02 = true;
            ((SQk) sQn).A01 = true;
            ((SQk) sQn).A00 = 0.5f;
            ((SQk) sQn).A00 = TUO.A01(0.5f);
            sQn.A03 = Color.rgb(140, 234, 255);
            sQn.A02 = 85;
            sQn.A01 = 2.5f;
            sQn.A09 = false;
            sQn.A05 = C0RG.A00;
            sQn.A06 = null;
            sQn.A00 = 8.0f;
            sQn.A04 = new TEH();
            sQn.A08 = true;
            sQn.A07 = true;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            sQn.A06 = arrayListA0t2;
            arrayListA0t2.clear();
            AnonymousClass001.A1J(arrayListA0t2, Color.rgb(140, 234, 255));
            SQf sQf = ((AbstractC56362S3g) sQd).A08;
            sQf.A06 = new C59356Tms(sQd);
            C56368S3n c56368S3n = sQd.A00;
            c56368S3n.A08 = "MMM dd";
            MigColorScheme migColorScheme2 = sQd.A01;
            ((TDM) sQf).A03 = migColorScheme2 != null ? migColorScheme2.BCT() : -12303292;
            SQf sQf2 = ((AbstractC56362S3g) sQd).A08;
            ((SQj) sQf2).A03 = f;
            sQf2.A0A = true;
            SQg sQg = ((SQe) sQd).A05;
            sQg.A06 = new C59357Tmt(sQd);
            c56368S3n.A0A = new C29962E3d(sQd, 4);
            ((TDM) sQg).A03 = migColorScheme2 != null ? migColorScheme2.BCT() : -12303292;
            int iB7L = migColorScheme2 != null ? migColorScheme2.B7L() : -16776961;
            List listA0t = ((AbstractC59358Tmu) sQn).A04;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                ((AbstractC59358Tmu) sQn).A04 = listA0t;
            }
            listA0t.clear();
            ((AbstractC59358Tmu) sQn).A04.add(Integer.valueOf(iB7L));
            sQn.A01 = TUO.A01(2.0f);
            ((AbstractC59358Tmu) sQn).A06 = false;
            sQn.A08 = false;
            sQn.A09 = true;
            sQn.A03 = migColorScheme2 != null ? migColorScheme2.B7L() : -16776961;
            sQn.A02 = 20;
            sQn.A07 = true;
            ((SQk) sQn).A02 = true;
            ((SQk) sQn).A01 = true;
            ((SQk) sQn).A02 = false;
            ((SQk) sQn).A01 = false;
            sQn.A06 = C24750yX.A07(Integer.valueOf(AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0)));
            sQn.A00 = TUO.A01(1.0f);
            ((AbstractC59358Tmu) sQn).A06 = false;
            ((SQk) sQn).A02 = true;
            ((SQo) sQn).A00 = AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0);
            ((SQk) sQn).A00 = TUO.A01(1.0f);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            arrayListA0t3.add(sQn);
            SQm sQm = new SQm();
            sQm.A04 = -3.4028235E38f;
            sQm.A05 = Float.MAX_VALUE;
            sQm.A02 = -3.4028235E38f;
            sQm.A03 = Float.MAX_VALUE;
            sQm.A00 = -3.4028235E38f;
            sQm.A01 = Float.MAX_VALUE;
            sQm.A06 = arrayListA0t3;
            sQm.A04 = -3.4028235E38f;
            sQm.A05 = Float.MAX_VALUE;
            sQm.A02 = -3.4028235E38f;
            sQm.A03 = Float.MAX_VALUE;
            Iterator it2 = arrayListA0t3.iterator();
            while (it2.hasNext()) {
                InterfaceC60133U9x interfaceC60133U9x2 = (InterfaceC60133U9x) it2.next();
                float f4 = sQm.A04;
                SQl sQl = (SQl) interfaceC60133U9x2;
                float f5 = sQl.A02;
                if (f4 < f5) {
                    sQm.A04 = f5;
                }
                float f6 = sQm.A05;
                float f7 = sQl.A03;
                if (f6 > f7) {
                    sQm.A05 = f7;
                }
                float f8 = sQm.A02;
                float f9 = sQl.A00;
                if (f8 < f9) {
                    sQm.A02 = f9;
                }
                float f10 = sQm.A03;
                float f11 = sQl.A01;
                if (f10 > f11) {
                    sQm.A03 = f11;
                }
                if (sQm.A00 < f5) {
                    sQm.A00 = f5;
                }
                if (sQm.A01 > f7) {
                    sQm.A01 = f7;
                }
            }
            sQm.A00 = -3.4028235E38f;
            sQm.A01 = Float.MAX_VALUE;
            Iterator it3 = arrayListA0t3.iterator();
            if (it3.hasNext() && (interfaceC60133U9x = (InterfaceC60133U9x) it3.next()) != null) {
                SQl sQl2 = (SQl) interfaceC60133U9x;
                sQm.A00 = sQl2.A02;
                sQm.A01 = sQl2.A03;
                Iterator it4 = arrayListA0t3.iterator();
                while (it4.hasNext()) {
                    SQl sQl3 = (SQl) ((InterfaceC60133U9x) it4.next());
                    float f12 = sQl3.A03;
                    if (f12 < sQm.A01) {
                        sQm.A01 = f12;
                    }
                    float f13 = sQl3.A02;
                    if (f13 > sQm.A00) {
                        sQm.A00 = f13;
                    }
                }
            }
            Iterator it5 = arrayListA0t3.iterator();
            while (it5.hasNext()) {
                it5.next();
            }
            Iterator it6 = sQm.A06.iterator();
            while (it6.hasNext()) {
                it6.next();
            }
            ((AbstractC56362S3g) sQd).A09 = sQm;
            sQd.A0L = false;
            float f14 = sQm.A05;
            float f15 = sQm.A04;
            float fA00 = TUO.A00(sQm.A00() < 2 ? Math.max(Math.abs(f14), Math.abs(f15)) : AbstractC165607oQ.A01(f15, f14));
            ((AbstractC56362S3g) sQd).A0A.A00(Float.isInfinite(fA00) ? 0 : ((int) Math.ceil(-Math.log10(fA00))) + 2);
            Iterator it7 = ((AbstractC56362S3g) sQd).A09.A06.iterator();
            while (it7.hasNext()) {
                AbstractC59358Tmu abstractC59358Tmu = (AbstractC59358Tmu) ((InterfaceC60133U9x) it7.next());
                C57241SjT c57241SjT = abstractC59358Tmu.A07;
                if (c57241SjT == null || c57241SjT == ((AbstractC56362S3g) sQd).A0A) {
                    C57241SjT c57241SjT2 = ((AbstractC56362S3g) sQd).A0A;
                    if (c57241SjT2 != null) {
                        abstractC59358Tmu.A07 = c57241SjT2;
                    }
                }
            }
            sQd.A03();
        }
        sQd.invalidate();
    }

    @Override // p000X.AbstractC56362S3g, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1383610021);
        SQx sQx = ((AbstractC56362S3g) this).A0D;
        if (sQx != null && (sQx instanceof SQt)) {
            SQt sQt = (SQt) sQx;
            Canvas canvas = sQt.A01;
            if (canvas != null) {
                canvas.setBitmap(null);
                sQt.A01 = null;
            }
            WeakReference weakReference = sQt.A07;
            if (weakReference != null) {
                ((Bitmap) weakReference.get()).recycle();
                sQt.A07.clear();
                sQt.A07 = null;
            }
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-837909768, iA06);
    }
}
