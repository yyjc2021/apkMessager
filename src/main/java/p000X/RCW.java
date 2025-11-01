package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* loaded from: classes10.dex */
public final class RCW implements InterfaceC55880RrZ {
    public C52544PpD A00;
    public C52478Po2 A01;
    public C52405Pml A02;
    public C52406Pmm A03;
    public List A04;

    public static final HashMap A00(C52545PpE c52545PpE) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("fade_type", c52545PpE.A02);
        mapA0w.put("fade_start_timestamp", Float.valueOf(c52545PpE.A01 / 1000.0f));
        mapA0w.put("fade_duration", Float.valueOf(c52545PpE.A00 / 1000.0f));
        return mapA0w;
    }

    @Override // p000X.InterfaceC55880RrZ
    public String ArH() {
        return "creative_tools";
    }

    @Override // p000X.InterfaceC55880RrZ
    public ArrayList Awj() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            Uri uri = ((C52404Pmk) it.next()).A00.A01;
            if ("file".equals(uri.getScheme())) {
                arrayListA0t.add(uri);
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC55880RrZ
    public String BDC(Map map) {
        C52756Psr c52756Psr;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(map);
        C52544PpD c52544PpD = this.A00;
        if (c52544PpD != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("top_color", c52544PpD.A02);
            mapA0w.put("bottom_color", c52544PpD.A01);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("type", "AspectRatio");
            mapA0w2.put("params", mapA0w);
            arrayListA19.add(mapA0w2);
        }
        for (C52404Pmk c52404Pmk : this.A04) {
            HashMap mapA0w3 = AnonymousClass001.A0w();
            mapA0w3.put("type", "Overlay");
            HashMap mapA0w4 = AnonymousClass001.A0w();
            C52546PpF c52546PpF = c52404Pmk.A00;
            mapA0w4.put("leftPercentage", Float.valueOf(c52546PpF.A02.A01));
            mapA0w4.put("topPercentage", Float.valueOf(c52546PpF.A02.A02));
            mapA0w4.put("widthPercentage", Float.valueOf(c52546PpF.A02.A03));
            mapA0w4.put("heightPercentage", Float.valueOf(c52546PpF.A02.A00));
            mapA0w4.put("rotationDegree", Float.valueOf(c52546PpF.A00));
            mapA0w3.put("params", mapA0w4);
            Uri uri = c52404Pmk.A00.A01;
            if ("file".equals(uri.getScheme())) {
                c52756Psr = (C52756Psr) map.get(uri);
                if (c52756Psr == null) {
                    throw AnonymousClass001.A0P(C18N.A0x(Locale.ROOT, "Cannot lookup server asset for %s", AbstractC44811L6q.A1a(uri.toString(), 1)));
                }
            } else {
                c52756Psr = new C52756Psr();
                c52756Psr.A00 = uri;
            }
            mapA0w3.put("asset", c52756Psr.A00());
            arrayListA19.add(mapA0w3);
        }
        C52478Po2 c52478Po2 = this.A01;
        if (c52478Po2 != null) {
            HashMap mapA0w5 = AnonymousClass001.A0w();
            mapA0w5.put("type", "MusicSticker");
            HashMap mapA0w6 = AnonymousClass001.A0w();
            C52725PsJ c52725PsJ = c52478Po2.A00;
            mapA0w6.put("aa_fade_in", A00(c52725PsJ.A02));
            mapA0w6.put("aa_fade_out", A00(c52725PsJ.A03));
            mapA0w6.put("aa_volume_adjustment", Float.valueOf(c52725PsJ.A00));
            C51764P1g c51764P1g = c52725PsJ.A04;
            HashMap mapA0w7 = AnonymousClass001.A0w();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            mapA0w7.put("trim_before_start", Float.valueOf(c51764P1g.A02(timeUnit) / 1000.0f));
            mapA0w7.put("trim_after_end", Float.valueOf(c51764P1g.A01(timeUnit) / 1000.0f));
            mapA0w6.put("aa_trim", mapA0w7);
            mapA0w6.put("ua_volume_adjustment", Float.valueOf(c52725PsJ.A01));
            mapA0w6.put("ua_volume_muted", Boolean.valueOf(c52725PsJ.A0D));
            if (c52478Po2.A01) {
                HashMap mapA0w8 = AnonymousClass001.A0w();
                String str = c52725PsJ.A09;
                if (str != null && str.length() != 0) {
                    mapA0w8.put("lyrics_usage_type", String.valueOf(str));
                }
                String str2 = c52725PsJ.A0B;
                if (str2 != null && str2.length() != 0) {
                    mapA0w8.put(ECE.A00(619), String.valueOf(str2));
                }
                String str3 = c52725PsJ.A0A;
                if (str3 != null && str3.length() != 0) {
                    mapA0w8.put(AbstractC44809L6o.A00(471), String.valueOf(str3));
                }
                String str4 = c52725PsJ.A07;
                if (str4 != null && str4.length() != 0) {
                    mapA0w8.put("audio_library_product", String.valueOf(str4));
                }
                String str5 = c52725PsJ.A08;
                if (str5 != null && str5.length() != 0) {
                    mapA0w8.put("audio_section_tag_id", String.valueOf(str5));
                }
                Boolean bool = c52725PsJ.A05;
                if (bool != null) {
                    mapA0w8.put(ECE.A00(553), bool);
                }
                mapA0w6.put("product_data", mapA0w8);
            }
            mapA0w5.put("params", mapA0w6);
            HashMap mapA0w9 = AnonymousClass001.A0w();
            mapA0w9.put("type", "EntAudioAsset");
            C52725PsJ c52725PsJ2 = c52478Po2.A00;
            mapA0w9.put("value", c52725PsJ2.A06);
            mapA0w9.put("is_custom_audio_asset", Boolean.valueOf(c52725PsJ2.A0C));
            mapA0w5.put("asset", mapA0w9);
            arrayListA19.add(mapA0w5);
        }
        C52405Pml c52405Pml = this.A02;
        if (c52405Pml != null) {
            HashMap mapA0w10 = AnonymousClass001.A0w();
            mapA0w10.put("type", "PhotoToVideo");
            HashMap mapA0w11 = AnonymousClass001.A0w();
            C52471Pnv c52471Pnv = c52405Pml.A00;
            mapA0w11.put("framerate", Integer.valueOf(c52471Pnv.A01));
            mapA0w11.put(TraceFieldType.Duration, Integer.valueOf(c52471Pnv.A00));
            mapA0w10.put("params", mapA0w11);
            arrayListA19.add(mapA0w10);
        }
        C52406Pmm c52406Pmm = this.A03;
        if (c52406Pmm != null) {
            HashMap mapA0w12 = AnonymousClass001.A0w();
            mapA0w12.put("type", "SuperResolution");
            HashMap mapA0w13 = AnonymousClass001.A0w();
            mapA0w13.put("strategy", Integer.valueOf(Q8D.A00(c52406Pmm.A00.A00)));
            mapA0w12.put("params", mapA0w13);
            arrayListA19.add(mapA0w12);
        }
        String string = new JSONArray((Collection) arrayListA19).toString();
        if (string != null) {
            return string;
        }
        throw AnonymousClass001.A0O();
    }
}
