package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qlr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54015Qlr {
    public int A00;
    public InterfaceC50405ORe A01;
    public InterfaceC55860RrE A02;
    public C104044tm A03;
    public C53733QZw A04;
    public QQI A05;
    public InterfaceC55959RtF A06;
    public InterfaceC55942Rst A07;
    public InterfaceC55944Rsv A08;
    public QPc A09;
    public InterfaceC55880RrZ A0A;
    public Integer A0B;
    public String A0C;
    public List A0D;
    public Map A0E;
    public ExecutorService A0F;
    public String A0G;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.Qlr) */
    public static final synchronized void A00(C52312PkR c52312PkR, C54015Qlr c54015Qlr) {
        synchronized (c54015Qlr) {
            c54015Qlr.A01 = null;
            if (c54015Qlr.A0B == C0RG.A01) {
                InterfaceC55959RtF interfaceC55959RtF = c54015Qlr.A06;
                if (interfaceC55959RtF != null) {
                    interfaceC55959RtF.cancel();
                }
                A03(c54015Qlr, c52312PkR);
            }
        }
    }

    public static final void A01(C54015Qlr c54015Qlr) throws JSONException {
        try {
            InterfaceC55880RrZ interfaceC55880RrZ = c54015Qlr.A0A;
            c54015Qlr.A0G = interfaceC55880RrZ.BDC(c54015Qlr.A0E);
            InterfaceC55942Rst interfaceC55942Rst = c54015Qlr.A07;
            if (interfaceC55942Rst == null) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("creative_tools_request", ECE.A00(207));
                A04(c54015Qlr, C24750yX.A03(jSONObjectA15));
                return;
            }
            Uri.Builder builder = new Uri.Builder();
            Uri.Builder builderScheme = builder.scheme("https");
            C104044tm c104044tm = c54015Qlr.A03;
            Uri.Builder builderAppendPath = builderScheme.encodedAuthority(AbstractC10760Rg.A0Z("graph-video.", "facebook.com")).appendPath("v2.6");
            QQI qqi = c54015Qlr.A05;
            C52780PtG c52780PtG = qqi.A0d;
            AnonymousClass066.A00(c52780PtG);
            builderAppendPath.appendPath(String.valueOf(c52780PtG.A00)).appendPath("videos");
            URI uri = new URI(AbstractC44811L6q.A0U(builder));
            C53733QZw c53733QZw = c54015Qlr.A04;
            C52401Pmh c52401Pmh = qqi.A0X;
            LinkedHashMap linkedHashMapA04 = C05A.A04(interfaceC55942Rst.BFG(c53733QZw, c52401Pmh != null ? c52401Pmh.A00 : null));
            AbstractC36436HSr.A1U(c54015Qlr.A0G, interfaceC55880RrZ.ArH(), linkedHashMapA04);
            QPc qPc = c54015Qlr.A09;
            if (qPc == null) {
                throw AnonymousClass001.A0O();
            }
            linkedHashMapA04.put("video_id_original", C18N.A18(qPc.A01.A01.A00).getString(TraceFieldType.VideoId));
            c104044tm.A00(new C51736Oze(c54015Qlr), EnumC52156Pdg.A03, null, uri, linkedHashMapA04);
        } catch (URISyntaxException | JSONException e) {
            A03(c54015Qlr, e);
        }
    }

    public static final void A02(C54015Qlr c54015Qlr) throws IOException, C52312PkR {
        String path;
        int i = c54015Qlr.A00;
        List list = c54015Qlr.A0D;
        if (i < list.size()) {
            int i2 = c54015Qlr.A00;
            c54015Qlr.A00 = i2 + 1;
            Uri uri = (Uri) list.get(i2);
            if (uri == null || (path = uri.getPath()) == null) {
                return;
            }
            File fileA0G = AnonymousClass001.A0G(path);
            QQI qqi = c54015Qlr.A05;
            HashMap mapA01 = C54085QoJ.A01(qqi.A0V, qqi.A0W, AbstractC10760Rg.A0Z(c54015Qlr.A0C, "_servertools"));
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.putAll(mapA01);
            C51316OqH c51316OqH = qqi.A0A;
            AnonymousClass066.A00(c51316OqH);
            C24750yX.A0C(c51316OqH);
            C51313OqE c51313OqE = new C51313OqE(c51316OqH);
            c51313OqE.A0E = mapA0w;
            c51313OqE.A03(EnumC44931LCz.A0R);
            C51316OqH c51316OqH2 = new C51316OqH(c51313OqE);
            try {
                if (!(fileA0G.exists() && fileA0G.canRead() && fileA0G.length() != 0) && c54015Qlr.A05.A02.A08()) {
                    throw new C52312PkR(null, null, C18N.A0x(Locale.ROOT, "Error accessing localAsset failed for Server Sticker burning exists=%s; canRead=%s; mSourceFile=%s; fileLength=%s", Arrays.copyOf(new Object[]{Boolean.valueOf(fileA0G.exists()), Boolean.valueOf(fileA0G.canRead()), fileA0G.getPath(), Long.valueOf(fileA0G.length())}, 4)), Collections.emptyMap(), 0, 0L, false, false);
                }
                String strA00 = C7VD.A00(path, "image/png", false);
                InterfaceC55860RrE interfaceC55860RrE = c54015Qlr.A02;
                C44926LCt c44926LCt = new C44926LCt(fileA0G, strA00);
                R4X r4x = new R4X(uri, c54015Qlr);
                ExecutorService executorService = c54015Qlr.A0F;
                C24750yX.A0G(executorService, 2);
                R4W r4w = new R4W();
                r4w.A00 = r4x;
                r4w.A01 = executorService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54015Qlr.A01 = interfaceC55860RrE.DBu(c51316OqH2, c44926LCt, r4w);
            } catch (C52312PkR e) {
                A00(e, c54015Qlr);
            }
        }
    }

    public static final void A03(C54015Qlr c54015Qlr, Exception exc) {
        if (c54015Qlr.A0B == C0RG.A01) {
            c54015Qlr.A0B = C0RG.A0N;
            c54015Qlr.A08.C4a(exc);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.Qlr) */
    public static final synchronized void A04(C54015Qlr c54015Qlr, String str) {
        synchronized (c54015Qlr) {
            QPc qPc = c54015Qlr.A09;
            if (qPc == null) {
                throw AnonymousClass001.A0O();
            }
            C52402Pmi c52402Pmi = new C52402Pmi();
            c52402Pmi.A00 = str;
            C52653Pr1 c52653Pr1 = qPc.A01;
            C52402Pmi c52402Pmi2 = c52653Pr1.A00;
            Map map = c52653Pr1.A03;
            String str2 = c54015Qlr.A0G;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0J(c52402Pmi2, map);
            C52653Pr1 c52653Pr12 = new C52653Pr1();
            c52653Pr12.A01 = c52402Pmi;
            c52653Pr12.A00 = c52402Pmi2;
            c52653Pr12.A03 = map;
            c52653Pr12.A02 = str2;
            c52653Pr12.A04 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QPc qPc2 = new QPc(qPc.A00, c52653Pr12, qPc.A02);
            InterfaceC55944Rsv interfaceC55944Rsv = c54015Qlr.A08;
            interfaceC55944Rsv.CMr(1.0f);
            interfaceC55944Rsv.onSuccess(qPc2);
        }
    }
}
