package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RCP implements InterfaceC55944Rsv {
    public final C53721QZc A00;
    public final /* synthetic */ RC7 A01;

    public RCP(C53721QZc c53721QZc, RC7 rc7) {
        this.A01 = rc7;
        this.A00 = c53721QZc;
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void BtM(Object obj) {
        QQI qqi;
        Exception exc = (Exception) obj;
        C24750yX.A0G(exc, 0);
        C53721QZc c53721QZc = this.A00;
        C53721QZc.A00(c53721QZc, null, "media_upload_cancel", null, c53721QZc.A02.now() - c53721QZc.A00);
        Long l = c53721QZc.A01;
        if (l != null) {
            long jLongValue = l.longValue();
            C53446QHs c53446QHs = c53721QZc.A03;
            if (c53446QHs != null) {
                c53446QHs.A01.flowEndCancel(jLongValue, C18M.A00(2214));
            }
        }
        RC7 rc7 = this.A01;
        synchronized (rc7) {
            rc7.A0S.BtM(exc);
            rc7.A0R.Bt0(exc);
            qqi = rc7.A0O;
            InterfaceC55919RsN interfaceC55919RsN = qqi.A0c;
            if (interfaceC55919RsN != null) {
                interfaceC55919RsN.CcZ(exc);
            }
            RC7.A02(rc7);
            RC7.A01(rc7);
        }
        InterfaceC55879RrY interfaceC55879RrY = rc7.A0B;
        if (interfaceC55879RrY != null) {
            interfaceC55879RrY.DAo();
        }
        C52778PtE c52778PtE = qqi.A0Y;
        if (c52778PtE != null) {
            c52778PtE.A00("Cancelled upload");
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void C4a(Object obj) {
        Exception exc = (Exception) obj;
        C24750yX.A0G(exc, 0);
        this.A00.A02(exc);
        RC7 rc7 = this.A01;
        synchronized (rc7) {
            List list = rc7.A0U;
            int iIndexOf = list.indexOf(rc7.A09) + 1;
            if (iIndexOf < list.size()) {
                InterfaceC55959RtF interfaceC55959RtF = (InterfaceC55959RtF) list.get(iIndexOf);
                rc7.A09 = interfaceC55959RtF;
                rc7.A00 = iIndexOf;
                if (interfaceC55959RtF == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC55959RtF.DJi();
            } else {
                RC7.A03(rc7, exc);
            }
        }
        InterfaceC55879RrY interfaceC55879RrY = rc7.A0B;
        if (interfaceC55879RrY != null) {
            interfaceC55879RrY.DAo();
        }
        C52778PtE c52778PtE = rc7.A0O.A0Y;
        if (c52778PtE != null) {
            c52778PtE.A00("Failed upload");
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public void CMr(float f) {
        RC7 rc7 = this.A01;
        synchronized (rc7) {
            rc7.A0S.CMr(f);
            rc7.A0R.CMr(f);
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public void onStart() {
        this.A00.A01();
        InterfaceC55879RrY interfaceC55879RrY = this.A01.A0B;
        if (interfaceC55879RrY != null) {
            interfaceC55879RrY.AED();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0190  */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0AK] */
    @Override // p000X.InterfaceC55944Rsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        QQI qqi;
        String strOptString;
        Object c0ak;
        Object c0ak2;
        Long lA0h;
        C52402Pmi c52402Pmi;
        Long l;
        String strOptString2;
        String str;
        String strA0c;
        QPc qPc = (QPc) obj;
        C24750yX.A0G(qPc, 0);
        try {
            C52653Pr1 c52653Pr1 = qPc.A01;
            String str2 = c52653Pr1.A01.A00;
            if (str2 == null || str2.length() <= 0) {
                strOptString2 = null;
            } else {
                strOptString2 = C18N.A18(str2).optString(TraceFieldType.VideoId);
                Map map = this.A00.A04;
                String strA0c2 = AnonymousClass001.A0c(TraceFieldType.VideoId, map);
                if (strOptString2 != null && (strA0c2 == null || strA0c2.equals(ConstantsKt.CAMERA_ID_FRONT))) {
                    map.put(TraceFieldType.VideoId, strOptString2);
                }
            }
            Map map2 = c52653Pr1.A03;
            if (strOptString2 == null && map2 != null && !map2.isEmpty() && (str = ((C53928Qj7) C18O.A0u(map2).next()).A03) != null && str.length() > 0) {
                String strOptString3 = C18N.A18(str).optString("media_id");
                Map map3 = this.A00.A04;
                String strA0c3 = AnonymousClass001.A0c("media_item_fbid", map3);
                if (strOptString3 != null && ((strA0c3 == null || strA0c3.equals(ConstantsKt.CAMERA_ID_FRONT)) && map3.containsKey("source_type") && (strA0c = AnonymousClass001.A0c("source_type", map3)) != null && strA0c.length() > 0 && !C24750yX.areEqual(map3.get("source_type"), "direct") && !C24750yX.areEqual(map3.get("source_type"), "direct_permanent") && !C24750yX.areEqual(map3.get("source_type"), "direct_ephemeral"))) {
                    map3.put("media_item_fbid", strOptString3);
                }
            }
        } catch (JSONException unused) {
        }
        for (C53774Qan c53774Qan : qPc.A02) {
            PfR pfR = c53774Qan.A0L;
            if (pfR == PfR.A05 || pfR == PfR.A04) {
                C53603QRd c53603QRd = this.A01.A0N;
                int i = c53774Qan.A08;
                Map map4 = c53603QRd.A05;
                map4.put("target_color_space", AbstractC53613QSy.A00(i));
                map4.put("target_color_transfer", AbstractC53613QSy.A01(c53774Qan.A09));
            }
        }
        C53721QZc c53721QZc = this.A00;
        RC7 rc7 = this.A01;
        C53721QZc.A00(c53721QZc, null, C18M.A00(1562), rc7.A0N.A00(), c53721QZc.A02.now() - c53721QZc.A00);
        C53446QHs c53446QHs = c53721QZc.A03;
        if (c53446QHs != null && (l = c53721QZc.A01) != null) {
            c53446QHs.A01.flowEndSuccess(l.longValue());
        }
        synchronized (rc7) {
            QJ2 qj2 = rc7.A05;
            if (qj2 != null) {
                QJ2.A00(qj2, null, C18M.A00(1552));
            }
            rc7.A0S.onSuccess(qPc);
            rc7.A0R.CY3(qPc);
            qqi = rc7.A0O;
            InterfaceC55919RsN interfaceC55919RsN = qqi.A0c;
            if (interfaceC55919RsN != null) {
                interfaceC55919RsN.AD6(qPc);
            }
            RC7.A02(rc7);
            RC7.A01(rc7);
        }
        InterfaceC55879RrY interfaceC55879RrY = rc7.A0B;
        if (interfaceC55879RrY != null) {
            interfaceC55879RrY.AD5(qPc);
        }
        C52778PtE c52778PtE = qqi.A0Y;
        if (c52778PtE != null) {
            try {
                String str3 = rc7.A0T;
                C51316OqH c51316OqH = qqi.A0A;
                if (c51316OqH == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C104044tm c104044tm = qqi.A0C;
                if (c104044tm == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C104054tn c104054tn = new C104054tn(c104044tm);
                InterfaceC55736Rnb interfaceC55736Rnb = qqi.A0V;
                EnumC52195Pfc enumC52195Pfc = EnumC52195Pfc.A08;
                QNL qnl = c52778PtE.A01;
                C52816Ptu c52816Ptu = c52778PtE.A00;
                if (c52778PtE.A02 == null || (c52402Pmi = qPc.A01.A01) == null) {
                    strOptString = null;
                } else {
                    try {
                        strOptString = C18N.A18(c52402Pmi.A00).optString(TraceFieldType.VideoId);
                        C24750yX.A0C(strOptString);
                        if ("".equals(strOptString)) {
                        }
                    } catch (JSONException unused2) {
                    }
                }
                Collection collection = c52778PtE.A04;
                String str4 = c52778PtE.A03;
                C18P.A1I(qnl, c52816Ptu);
                C24750yX.A0G(str4, 9);
                QXM qxm = new QXM();
                qxm.A03 = qnl;
                qxm.A02 = c52816Ptu;
                qxm.A08 = str3;
                qxm.A00 = c51316OqH;
                qxm.A07 = strOptString;
                qxm.A01 = c104054tn;
                qxm.A04 = interfaceC55736Rnb;
                qxm.A05 = enumC52195Pfc;
                HashMap mapA0w = AnonymousClass001.A0w();
                qxm.A09 = mapA0w;
                if (collection != null && !collection.isEmpty()) {
                    mapA0w.put("media_features", AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, collection));
                }
                qxm.A06 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    QRb qRbA00 = qxm.A03.A00(qxm.A02);
                    String str5 = qxm.A07;
                    if (str5 == null) {
                        QXM.A01(null, qxm, C0RG.A0u, null);
                        qxm.A02.A00(null, C0RG.A1G, null, "Cannot parse media id from the response", null, qxm.A09);
                        qRbA00.A02();
                        return;
                    }
                    try {
                        File file = qRbA00.A01;
                        String[] list = file.list(C54704RJd.A00);
                        if (list != null && list.length != 0) {
                            File fileA0F = AnonymousClass001.A0F(file, list[0]);
                            C0KJ.A02(fileA0F, AnonymousClass062.A05, new C22611AoV(qRbA00, 2));
                            fileA0F.delete();
                        }
                        c0ak = C0Es.A00;
                    } catch (Throwable th) {
                        c0ak = new C0AK(th);
                    }
                    Throwable thA00 = C0AW.A00(c0ak);
                    if (thA00 != null) {
                        qRbA00.A00.A01(C0RG.A00, null, null, null, null, null, thA00, C05A.A0E(), null);
                    }
                    String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, qRbA00.A04, null);
                    Iterator it = qRbA00.A01(strA0j).iterator();
                    while (it.hasNext()) {
                        QXM.A00((P12) it.next(), qRbA00, qxm, str5);
                    }
                    C24750yX.A0G(strA0j, 0);
                    try {
                        File file2 = qRbA00.A01;
                        String[] list2 = file2.list(C54705RJe.A00);
                        if (list2 != null) {
                            c0ak2 = AnonymousClass001.A0t();
                            for (String str6 : list2) {
                                List listA0N = AbstractC18130li.A0N(AbstractC18130li.A0E(".wav", AbstractC18130li.A0D("preview_audio_", str6)), new String[]{"_"}, 2);
                                if (listA0N.size() == 2 && (lA0h = AbstractC18180ln.A0h(C18N.A0w(listA0N, 1), 10)) != null) {
                                    long jLongValue = lA0h.longValue();
                                    String str7 = qRbA00.A03;
                                    String strA0e = AbstractC44811L6q.A0e(AnonymousClass001.A0F(file2, str6));
                                    String strA0i = AbstractC44811L6q.A0i(listA0N, 0);
                                    Integer num = C0RG.A00;
                                    C24750yX.A0G(str7, 1);
                                    C18O.A1O(strA0i, 2, num);
                                    P12 p12 = new P12();
                                    p12.A06 = str7;
                                    p12.A05 = strA0i;
                                    p12.A03 = strA0e;
                                    p12.A04 = "audio/wav";
                                    p12.A00 = jLongValue;
                                    p12.A02 = num;
                                    p12.A07 = strA0j;
                                    p12.A01 = false;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c0ak2.add(p12);
                                }
                            }
                        } else {
                            c0ak2 = 0;
                        }
                    } catch (Throwable th2) {
                        c0ak2 = new C0AK(th2);
                    }
                    Throwable thA002 = C0AW.A00(c0ak2);
                    List list3 = c0ak2;
                    if (thA002 != null) {
                        qRbA00.A00.A01(C0RG.A00, null, null, null, null, null, thA002, null, null);
                        list3 = null;
                    }
                    List list4 = list3;
                    if (list4 == null) {
                        list4 = C17700kr.A00;
                    }
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        QXM.A00((P12) it2.next(), qRbA00, qxm, str5);
                    }
                } catch (Throwable th3) {
                    qxm.A02.A01(C0RG.A1G, null, null, qxm.A08, qxm.A07, "Critical failure", th3, null, qxm.A09);
                }
            } catch (Throwable th4) {
                c52778PtE.A00.A00(null, C0RG.A00, null, null, th4, null);
            }
        }
    }
}
