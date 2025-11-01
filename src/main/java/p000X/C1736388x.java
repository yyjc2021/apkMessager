package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.View;
import androidx.compose.runtime.MutableState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.88x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1736388x implements InterfaceC56030Ruc {
    public final /* synthetic */ C167327sI A00;

    public C1736388x(C167327sI c167327sI) {
        this.A00 = c167327sI;
    }

    private final void A00() {
        C89L c89l;
        C167327sI c167327sI = this.A00;
        if (c167327sI.A1e.compareAndSet(false, true)) {
            if (C18N.A1X(c167327sI.A13, 36314292085661951L) && (c89l = c167327sI.A08) != null) {
                c89l.C67();
            }
            C167327sI.A0T(c167327sI);
        }
    }

    private final void A01(int i) {
        C167327sI c167327sI = this.A00;
        C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
        if (c6j9A0d == null || c6j9A0d.A04()) {
            return;
        }
        AbstractC93754aD.A14(c167327sI.A0o);
        c167327sI.A1E.A0J(c6j9A0d.A03.A0u, i);
    }

    public static final void A02(C1736388x c1736388x, int i) {
        Handler handler;
        if (i == 0) {
            C167327sI.A2f++;
            C167327sI c167327sI = c1736388x.A00;
            C89L c89l = c167327sI.A08;
            if (c89l != null) {
                c89l.BqN(true);
            }
            c167327sI.A01++;
            return;
        }
        C167327sI c167327sI2 = c1736388x.A00;
        if (c167327sI2.A0w() > 0.0f) {
            RunnableC21545AQv runnableC21545AQv = c167327sI2.A07;
            if (runnableC21545AQv != null) {
                Handler handler2 = c167327sI2.A03;
                if (handler2 != null) {
                    handler2.removeCallbacks(runnableC21545AQv);
                }
            } else {
                c167327sI2.A07 = new RunnableC21545AQv(c1736388x);
            }
            RunnableC21545AQv runnableC21545AQv2 = c167327sI2.A07;
            if (runnableC21545AQv2 == null || (handler = c167327sI2.A03) == null) {
                return;
            }
            handler.postDelayed(runnableC21545AQv2, i);
        }
    }

    private final boolean A03() {
        C167327sI c167327sI = this.A00;
        C0M4 c0m4 = c167327sI.A12.A00;
        if (!((A29) c0m4.get()).A01()) {
            return false;
        }
        boolean zA0m = C167327sI.A0m(c167327sI);
        A29 a29 = (A29) c0m4.get();
        if (zA0m) {
            if (a29.A03) {
                return a29.A02;
            }
            boolean zA1V = C18N.A1V(C1DO.A09, a29.A0A, 36322160465234531L);
            a29.A02 = zA1V;
            a29.A03 = true;
            return zA1V;
        }
        if (a29.A05) {
            return a29.A04;
        }
        boolean zA1V2 = C18N.A1V(C1DO.A09, a29.A0A, 36322160465300068L);
        a29.A04 = zA1V2;
        a29.A05 = true;
        return zA1V2;
    }

    @Override // p000X.InterfaceC56030Ruc
    public void BqD(C6J6 c6j6, int i) {
        String string;
        VideoPlayerParams videoPlayerParams;
        C167327sI c167327sI = this.A00;
        String str = null;
        HashMap mapA0F = C167327sI.A0F(null, c167327sI, C167327sI.A03(c167327sI));
        AtomicReference atomicReference = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
        mapA0F.put("audio_focus_loss_behavior", c6j6.name());
        mapA0F.put("audio_focus_change_code", String.valueOf(i));
        if (interfaceC22337AjyA0v == null || (string = Boolean.valueOf(interfaceC22337AjyA0v.Bbl()).toString()) == null) {
            string = StrictModeDI.empty;
        }
        mapA0F.put("groot_target_state_playing", string);
        C188978vO.A01(c167327sI.A16, AbstractC165627oS.A16(c167327sI), AbstractC165627oS.A17(atomicReference), c167327sI.A17(), "fbgroot_audioFocusLoss", mapA0F);
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            int iOrdinal = c6j6.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    c89l.BqC(c167327sI.BNI());
                }
            } else {
                C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
                if (c6j9A0d != null && (videoPlayerParams = c6j9A0d.A03) != null) {
                    str = videoPlayerParams.A0u;
                }
                c89l.CL3(EnumC105054wK.A24, EnumC189138ve.A06, str);
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Bz2(List list) {
        C89L c89l;
        C167327sI c167327sI = this.A00;
        if (!c167327sI.isPlaying() || (c89l = c167327sI.A08) == null) {
            return;
        }
        c89l.Bz2(list);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Bzd(String str, boolean z) {
        C89L c89l;
        C167327sI c167327sI = this.A00;
        if (!c167327sI.A2C || !z || str.length() <= 0 || (c89l = c167327sI.A08) == null) {
            return;
        }
        c89l.Cdu("VideoDecoder", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c5  */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C1t(C6PD c6pd, List list, boolean z) {
        String str;
        C89L c89l;
        VideoPlayerParams videoPlayerParams;
        C77173i9 c77173i9;
        String strGroup;
        String strGroup2;
        String str2;
        String str3;
        String str4;
        C89L c89l2;
        String str5;
        C167327sI c167327sI = this.A00;
        AtomicReference atomicReference = c167327sI.A1w;
        List list2 = (List) AbstractC165617oR.A0p(atomicReference);
        if (list != null && (list.size() != list2.size() || !list2.containsAll(list))) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            atomicReference.set(arrayListA0v);
            C89L c89l3 = c167327sI.A08;
            if (c89l3 != null) {
                c89l3.Bz8(arrayListA0v);
            }
        }
        C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
        String str6 = c6pd.mimeType;
        if (str6 == null || !C24750yX.A0W("video", 1, str6)) {
            String str7 = c6pd.mimeType;
            if (str7 != null && C24750yX.A0W("audio", 1, str7)) {
                C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
                if (c6j9A0d != null && (videoPlayerParams = c6j9A0d.A03) != null && (c77173i9 = videoPlayerParams.A0d) != null && c77173i9._children.size() >= 0) {
                    String string = c77173i9._children.size() != 0 ? C18N.A18(c77173i9.A0E(0).A0L()).getString("ei") : null;
                    C205179oL c205179oL = (C205179oL) C272118f.A01(67296);
                    if (string != null) {
                        Pattern pattern = AbstractC204399my.A00;
                        Matcher matcher = pattern.matcher(string);
                        C24750yX.A0C(matcher);
                        if (matcher.find() && (strGroup2 = matcher.group(1)) != null) {
                            AbstractC18140lj.A0Y(strGroup2, "AI\\u0040", "AI@");
                            HashMap map = c205179oL.A00;
                            Integer numValueOf = Integer.valueOf(string.hashCode());
                            Object c201809hv = map.get(numValueOf);
                            if (c201809hv == null) {
                                c201809hv = new C201809hv();
                            }
                            map.put(numValueOf, c201809hv);
                        }
                        Matcher matcher2 = pattern.matcher(string);
                        C24750yX.A0C(matcher2);
                        if (matcher2.find() && (strGroup = matcher2.group(1)) != null) {
                            AbstractC18140lj.A0Y(strGroup, "AI\\u0040", "AI@");
                            HashMap map2 = c205179oL.A00;
                            Integer numValueOf2 = Integer.valueOf(string.hashCode());
                            Object c201809hv2 = map2.get(numValueOf2);
                            if (c201809hv2 == null) {
                                c201809hv2 = new C201809hv();
                            }
                            map2.put(numValueOf2, c201809hv2);
                        }
                    }
                }
                AtomicReference atomicReference2 = c167327sI.A1v;
                atomicReference2.set(StringFormatUtil.formatStrLocaleSafe(", Audio: %dkbps", Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)));
                if (c188798v6A0Y != null) {
                    c188798v6A0Y.A03 = AbstractC10760Rg.A0Z((String) c167327sI.A29.get(), (String) atomicReference2.get());
                }
                C6PD c6pd2 = c167327sI.A0E;
                if (c6pd2 == null || c6pd2.roleFlag != 16) {
                    int i = c6pd.roleFlag;
                    if (i == 16) {
                        if (c6pd2 != null) {
                            int i2 = c6pd2.roleFlag;
                            i = c6pd.roleFlag;
                            if (i2 == i) {
                            }
                            c167327sI.A0E = c6pd;
                        }
                        C89L c89l4 = c167327sI.A08;
                        if (c89l4 != null) {
                            c89l4.BqK(c6pd2, c6pd);
                        }
                        if (c6pd.roleFlag == 16) {
                            C6PD c6pd3 = c167327sI.A0E;
                            if (c6pd3 == null || (str = c6pd3.language) == null) {
                                str = "original";
                            }
                            String str8 = c6pd.language;
                            String str9 = str8 != null ? str8 : "original";
                            String strBNI = c167327sI.BNI();
                            C62112rg c62112rgA0A = C18O.A0A(c167327sI.A0q, C18M.A00(975));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A5q(C39C.FB_REEL_AUTO_DUB_CONSUMPTION, "event");
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.put("lang_from", str);
                                mapA0w.put("lang_to", str9);
                                if (strBNI != null && strBNI.length() > 0) {
                                    c62112rgA0A.A6X(TraceFieldType.VideoId, C18O.A0c(strBNI));
                                }
                                c62112rgA0A.A6Z(C18M.A00(348), mapA0w);
                                c62112rgA0A.Beo();
                            }
                        }
                        c167327sI.A0E = c6pd;
                    }
                    if (i == 16) {
                        if (!C24750yX.areEqual(c6pd2 != null ? c6pd2.language : null, c6pd.language) && (c89l = c167327sI.A08) != null) {
                            c89l.BqK(c167327sI.A0E, c6pd);
                        }
                    }
                    c167327sI.A0E = c6pd;
                }
            }
        } else {
            AtomicReference atomicReference3 = c167327sI.A29;
            Integer numValueOf3 = Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            Integer numValueOf4 = Integer.valueOf(c6pd.width);
            Integer numValueOf5 = Integer.valueOf(c6pd.height);
            String str10 = c6pd.fbQualityLabel;
            String str11 = c6pd.fbEncodingTag;
            if (str11 == null) {
                str11 = "";
            }
            atomicReference3.set(StringFormatUtil.formatStrLocaleSafe("%dkbps, %dx%d, %s (%s)", numValueOf3, numValueOf4, numValueOf5, str10, str11));
            if (c188798v6A0Y != null) {
                c188798v6A0Y.A01 = c6pd.width;
                c188798v6A0Y.A00 = c6pd.height;
                c188798v6A0Y.A07 = c6pd.fbPlaybackResolutionMos;
                c188798v6A0Y.A06 = c6pd.fbPlaybackResolutionCsvqm;
                c188798v6A0Y.A09 = c6pd.fbUnifiedUploadResolutionMos;
                c188798v6A0Y.A04 = c6pd.fbPlaybackResolutionMosConfidence;
                c188798v6A0Y.A0C = c6pd.fbIsProtectedContent;
                c188798v6A0Y.A03 = AbstractC10760Rg.A0Z((String) atomicReference3.get(), (String) c167327sI.A1v.get());
                c188798v6A0Y.A05 = c6pd.fbQualityLabel;
                c188798v6A0Y.A0D = z;
            }
            c167327sI.A1W.set(false);
            if (c167327sI.A1O.enableCodecHistoryOverlayField) {
                String str12 = c6pd.codecs;
                String str13 = str12 != null ? str12 : "";
                List listA0w = C18O.A0w(str13, ".", 0);
                if (listA0w != null && !listA0w.isEmpty()) {
                    str13 = (String) listA0w.get(0);
                }
                if (!C24750yX.areEqual(str13, c167327sI.A0Q) && ((str5 = c167327sI.A0R) == null || str5.length() < 100)) {
                    String strA0Z = AbstractC10760Rg.A0Z(str5, str13);
                    c167327sI.A0R = strA0Z;
                    c167327sI.A0R = AbstractC10760Rg.A0M(strA0Z, ' ');
                    c167327sI.A0Q = str13;
                }
                String str14 = c167327sI.A0R;
                if (str14.length() > 0 && c167327sI.A2C && (c89l2 = c167327sI.A08) != null) {
                    c89l2.Cdu("VideoCodecHistory", str14);
                }
            }
        }
        c167327sI.A1C();
        String strA0Z2 = AbstractC10760Rg.A0Z((String) c167327sI.A29.get(), (String) c167327sI.A1v.get());
        C89L c89l5 = c167327sI.A08;
        if (c89l5 != null) {
            c89l5.CXN(strA0Z2);
            if (c167327sI.A2C) {
                c89l5.Cdu("Format", AbstractC10760Rg.A0Z(C167327sI.A0B(c188798v6A0Y, c167327sI), strA0Z2));
                if (c167327sI.A1o.get() && c188798v6A0Y != null) {
                    c89l5.Cdu("mos", C167327sI.A0E(c167327sI, c188798v6A0Y.A07, c188798v6A0Y.A04));
                    c89l5.Cdu("csvqm", C167327sI.A0D(c167327sI, c188798v6A0Y.A06));
                    c89l5.Cdu("uuMos", C167327sI.A0D(c167327sI, c188798v6A0Y.A09));
                    c89l5.Cdu("uumos_cs", String.valueOf(C167327sI.A09(c167327sI)));
                }
                String str15 = c6pd.fbVariantKey;
                if (str15 != null) {
                    c89l5.Cdu("FBVariantKey", str15);
                }
            }
        }
        if (c167327sI.A1T() && C18N.A1X(c167327sI.A13, 36314292085399805L)) {
            String str16 = c6pd.mimeType;
            if ((str16 == null || !AbstractC18130li.A0V(str16, "x-mp4-vtt", false) || c6pd.language == null || (str4 = c6pd.codecs) == null || !AbstractC18130li.A0V(str4, "wvtt", false)) && ((str2 = c6pd.mimeType) == null || !AbstractC18130li.A0V(str2, "cea-608", false))) {
                return;
            }
            AtomicReference atomicReference4 = c167327sI.A1u;
            String str17 = c6pd.mimeType;
            C24750yX.A0B(str17);
            String str18 = c6pd.mimeType;
            if (str18 != null) {
                str3 = !AbstractC18130li.A0V(str18, "cea-608", false) ? c6pd.codecs : "cea-608";
            }
            String str19 = c6pd.language;
            C7Ln c7Ln = new C7Ln();
            c7Ln.A02 = str17;
            c7Ln.A00 = str3;
            c7Ln.A01 = str19;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            atomicReference4.set(c7Ln);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C29() {
        C167327sI c167327sI = this.A00;
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.BoY();
        }
        c167327sI.A1b.set(true);
        if (C18N.A1X(C1CO.A08(), 36314292093919574L)) {
            AtomicBoolean atomicBoolean = c167327sI.A1Z;
            if (atomicBoolean.get() || !c167327sI.A1g.get()) {
                c167327sI.A05.A08();
            } else {
                atomicBoolean.set(true);
            }
        }
        C89L c89l2 = c167327sI.A08;
        if (c89l2 != null) {
            c89l2.Cdb();
        }
        if (C18N.A1X(c167327sI.A13, 36314292093002061L)) {
            A00();
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C3a(C53860QhX c53860QhX, String str) {
        this.A00.A21.set(new Pair(c53860QhX != null ? c53860QhX.A02 : "", str));
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C6w(String str) {
        boolean zA1V;
        if (A03()) {
            A29 a29 = (A29) C273418w.A0D(this.A00.A12);
            if (a29.A01) {
                zA1V = a29.A00;
            } else {
                zA1V = C18N.A1V(C1DO.A09, a29.A0A, 36322160465693290L);
                a29.A00 = zA1V;
                a29.A01 = true;
            }
            if (zA1V) {
                AbstractC205129oE.A00.get(str);
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C93(String str, byte[] bArr, long j) {
        C50977Ohx c50977Ohx = (C50977Ohx) this.A00.A1x.get();
        if (!AbstractC16250gj.A1D("urn:fb:ads_meta", "urn:fb:lvstickr", "urn:fb:interactive_plugin").contains(str) || c50977Ohx == null) {
            return;
        }
        c50977Ohx.A0B(r3.A0z(), "IMF_DOWNLOAD", 0L, str, String.valueOf(j), new String(bArr, AnonymousClass062.A05));
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C9G() {
        C167327sI c167327sI = this.A00;
        if (C167327sI.A0m(c167327sI)) {
            C167327sI.A0R(c167327sI.B6J(), c167327sI, c167327sI.BNI());
            c167327sI.A1E.A0A(c167327sI.B6J(), c167327sI.BNI());
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            int iAhp = c167327sI.Ahp();
            C52R c52r = c50977OhxA0Z.A0b;
            String strValueOf = String.valueOf(c50977OhxA0Z.A0d.A13());
            String str = c50977OhxA0Z.A08.A0u;
            PlayerOrigin playerOrigin = c50977OhxA0Z.A17;
            C6I3 c6i3 = c50977OhxA0Z.A13;
            C18O.A1L(playerOrigin, 2, c6i3);
            C1BN.A09();
            if ((C52R.A06(c52r) || AbstractC131976Ja.A00()) && str != null) {
                int iHashCode = str.hashCode();
                QuickPerformanceLogger quickPerformanceLogger = c52r.A0F;
                quickPerformanceLogger.markerStart(1900578, iHashCode);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                builderA0O.put("state", "RENDERED");
                builderA0O.put("time_ms", String.valueOf(System.currentTimeMillis()));
                builderA0O.put(TraceFieldType.VideoId, str);
                builderA0O.put("player_id", strValueOf);
                builderA0O.put("video_playback_position_ms", String.valueOf(iAhp));
                builderA0O.put("player_origin", playerOrigin.toString());
                builderA0O.put("player_type", c6i3.toString());
                String str2 = c52r.A08.A01;
                if (str2 != null) {
                    builderA0O.put(AnonymousClass000.A00(26), str2);
                }
                C52R.A02(c52r, AbstractC93744aC.A0R(builderA0O), 1900578, iHashCode);
                quickPerformanceLogger.markerEnd(1900578, iHashCode, (short) 2);
            }
        }
        if (C18N.A1X(c167327sI.A13, 36314292093002061L)) {
            return;
        }
        A00();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CBn(boolean z) {
        C167327sI c167327sI = this.A00;
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            if (z) {
                c89l.CHi(EnumC52206Pfv.A0H, EnumC51000OiK.A0e, true);
            } else {
                c89l.CHi(null, null, false);
            }
            c167327sI.A0c = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        if (r27.equals(p000X.AbstractC93724aA.A00(490)) == false) goto L39;
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x01d6: MOVE (r19 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:54:0x01c4 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x01da: INVOKE 
      (r13v1 ?? I:X.Ohx)
      (r14v0 ?? I:long)
      (r16v0 ?? I:java.lang.String)
      (r17 I:long)
      (r19 I:java.lang.String)
      (r20 I:java.lang.String)
      (r21 I:java.lang.String)
     VIRTUAL call: X.Ohx.A0B(long, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String):void A[MD:(long, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String):void (m)], block:B:54:0x01c4 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01d1: INVOKE (r0v3 ?? I:java.lang.String), (r2 I:byte[]), (r3 I:java.nio.charset.Charset) DIRECT call: java.lang.String.<init>(byte[], java.nio.charset.Charset):void A[MD:(byte[], java.nio.charset.Charset):void (c)], block:B:54:0x01c4 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x01c9: INVOKE (r20 I:java.lang.String) = (r22 I:long) STATIC call: java.lang.String.valueOf(long):java.lang.String A[MD:(long):java.lang.String (c)], block:B:54:0x01c4 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013b A[Catch: JSONException -> 0x01c2, TryCatch #0 {JSONException -> 0x01c2, blocks: (B:3:0x000d, B:6:0x002c, B:7:0x0045, B:8:0x0049, B:40:0x013b, B:10:0x004e, B:12:0x0054, B:14:0x0058, B:16:0x0062, B:18:0x0068, B:20:0x0089, B:22:0x0093, B:24:0x0099, B:26:0x00b0, B:27:0x0108, B:29:0x010c, B:30:0x010f, B:32:0x0117, B:34:0x0124, B:42:0x0155, B:44:0x018c, B:46:0x01a2, B:48:0x01a9, B:47:0x01a6, B:49:0x01ac, B:51:0x01be, B:37:0x012d), top: B:56:0x000d }] */
    /* JADX WARN: Type inference failed for: r22v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte[]] */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CBo(String str, byte[] bArr, long j, long j2) throws JSONException {
        ?? r22;
        ?? r2;
        String str2;
        long jA0B;
        C167327sI c167327sI = this.A00;
        C50977Ohx c50977Ohx = (C50977Ohx) c167327sI.A1x.get();
        try {
            if (AbstractC16250gj.A1D("urn:fb:ads_meta", "urn:fb:lvstickr", "urn:fb:interactive_plugin").contains(str) && c50977Ohx != 0) {
                c50977Ohx.A0B(c167327sI.A0z(), "IMF_RENDER", j2, str, String.valueOf(j), new String(bArr, AnonymousClass062.A05));
            }
            switch (str.hashCode()) {
                case -1940687515:
                    if (str.equals("urn:fb:interactive_plugin")) {
                        JSONObject jSONObject = C18N.A18(new String(bArr, AnonymousClass062.A05)).getJSONObject("imf");
                        String string = jSONObject.getString("pluginEventType");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("pluginEventData");
                        C89L c89l = c167327sI.A08;
                        if (c89l != null) {
                            C24750yX.A0F(string);
                            C24750yX.A0F(jSONObject2);
                            c89l.C9j(string, jSONObject2);
                            break;
                        }
                    }
                    if (c50977Ohx != 0) {
                        c50977Ohx.A0B(c167327sI.A0z(), "INVALID_TOPIC", j2, str, String.valueOf(j), new String(bArr, AnonymousClass062.A05));
                        break;
                    }
                    break;
                case -1811704235:
                    if (!str.equals("urn:fb:metadata:deflate")) {
                        if (c50977Ohx != 0) {
                        }
                    }
                    String str3 = new String(bArr, AnonymousClass062.A05);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    JSONObject jSONObject3 = C18N.A18(str3).getJSONObject("rosterData");
                    arrayListA0t.add(Long.valueOf(jSONObject3.getLong("activeSpeaker")));
                    JSONArray jSONArray = jSONObject3.getJSONArray("speakerInfoList");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject4 = jSONArray.getJSONObject(i);
                        long j3 = jSONObject4.getLong("id");
                        boolean z = jSONObject4.getBoolean("audioMuted");
                        Long lValueOf = Long.valueOf(j3);
                        if (z) {
                            arrayListA0t2.add(lValueOf);
                        } else {
                            arrayListA0t3.add(lValueOf);
                        }
                    }
                    AAR aar = new AAR();
                    aar.A00 = arrayListA0t;
                    aar.A01 = arrayListA0t2;
                    aar.A02 = arrayListA0t3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C89L c89l2 = c167327sI.A08;
                    if (c89l2 != null) {
                        c89l2.C8b(aar);
                        break;
                    }
                    break;
                case 524389545:
                    if (str.equals("urn:fb:ads_meta")) {
                        C89L c89l3 = c167327sI.A08;
                        if (c89l3 != null) {
                            c89l3.C9h(bArr, j, j2);
                            break;
                        }
                    }
                    if (c50977Ohx != 0) {
                    }
                    break;
                case 880984996:
                    break;
                case 1329903713:
                    if (str.equals("urn:fb:lvstickr")) {
                        JSONArray jSONArray2 = new JSONArray(new String(bArr, AnonymousClass062.A05));
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                            String string2 = jSONObject5.getJSONObject("segmentParams").getJSONObject("interactiveSegmentParams").getJSONObject("extraData").getString("stickerType");
                            String string3 = jSONObject5.getString("sourceMediaInputName");
                            JSONObject jSONObject6 = jSONObject5.getJSONObject("effect");
                            C24750yX.A0F(string3);
                            C24750yX.A0F(string2);
                            jSONObject6.getDouble("x");
                            jSONObject6.getDouble("y");
                            jSONObject6.getDouble(Property.ICON_TEXT_FIT_WIDTH);
                            jSONObject6.getDouble(Property.ICON_TEXT_FIT_HEIGHT);
                            jSONObject6.getDouble("degrees");
                            C24750yX.A0G(string3, 1);
                            C24750yX.A0G(string2, 2);
                            arrayListA0t4.add(new C198809aP());
                        }
                        C89L c89l4 = c167327sI.A08;
                        if (c89l4 != null) {
                            c89l4.CWs(arrayListA0t4);
                        }
                        C131276Fw c131276Fw = c167327sI.A1E;
                        String strBNI = c167327sI.BNI();
                        if (strBNI != null) {
                            HashMap map = c131276Fw.A0F;
                            C9VM c9vm = new C9VM();
                            c9vm.A00 = arrayListA0t4;
                            map.put(strBNI, c9vm);
                            break;
                        }
                    }
                    if (c50977Ohx != 0) {
                    }
                    break;
                default:
                    if (c50977Ohx != 0) {
                    }
                    break;
            }
        } catch (JSONException unused) {
            if (c50977Ohx != 0) {
                c50977Ohx.A0B(c167327sI.A0z(), "IMF_JSON_PARSE_FAILURE", jA0B, str2, String.valueOf((long) r22), new String((byte[]) r2, AnonymousClass062.A05));
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CFU(Object obj) {
        obj.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01cf  */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CKZ(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp) {
        String strA19;
        C52419Pn0 c52419Pn0;
        VideoPlayerParams videoPlayerParamsBNR;
        String str;
        Uri uri;
        String string;
        C167327sI c167327sI = this.A00;
        String str2 = c53860QhX.A02;
        c167327sI.A0O = str2;
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A1B = c167327sI.A0O;
        }
        AbstractC93754aD.A14(c167327sI.A0o);
        AtomicBoolean atomicBoolean = c167327sI.A1X;
        boolean z = false;
        if (atomicBoolean.get() || !C18N.A1X(C1CO.A03(), 72339885074091455L)) {
            Object obj = c167327sI.A0N;
            if (obj != null) {
                c167327sI.A0r.A02(obj);
            }
            atomicBoolean.set(false);
        }
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        if (enumC51000OiK == EnumC51000OiK.A0Q) {
            c167327sI.A1d.set(true);
            C115545c3 c115545c3 = c167327sI.A19;
            C24750yX.A0B(str2);
            String strA00 = c167327sI.A18.A00(c167327sI.BNI());
            C6J9 c6j9BB3 = c167327sI.BB3();
            if (c6j9BB3 != null && (videoPlayerParamsBNR = c167327sI.BNR()) != null) {
                PlayerOrigin playerOriginB6J = c167327sI.B6J();
                if (playerOriginB6J == null) {
                    playerOriginB6J = PlayerOrigin.A0m;
                }
                C6I3 c6i3B6N = c167327sI.B6N();
                int iAhp = c167327sI.Ahp();
                c115545c3.A0l(c6i3B6N, EnumC52206Pfv.A0E, playerOriginB6J, videoPlayerParamsBNR, strA00, str2, iAhp);
                if (str2.equals(AbstractC93724aA.A00(368))) {
                    str = "No replica number given";
                } else {
                    VideoDataSource videoDataSource = videoPlayerParamsBNR.A0a;
                    if (videoDataSource == null || (uri = videoDataSource.A07) == null || (string = uri.toString()) == null) {
                        str = "could not retrieve original url";
                    } else {
                        String strA0Z = AbstractC10760Rg.A0Z("&replica=", str2);
                        String strReplaceFirst = string.replaceFirst("&replica=\\d+", strA0Z);
                        if (strReplaceFirst.contains(strA0Z)) {
                            C6J1 c6j1 = new C6J1();
                            VideoPlayerParams videoPlayerParams = c6j9BB3.A03;
                            C24750yX.A0C(videoPlayerParams);
                            c6j1.A00(videoPlayerParams);
                            if (c6j1.A0Z == null) {
                                str = "could not retrieve video data source";
                            } else {
                                try {
                                    Uri uriA04 = C0C4.A04(strReplaceFirst);
                                    C24750yX.A0F(uriA04);
                                    C45V c45vA00 = C4NU.A00(c6j1.A0Z);
                                    c45vA00.A03 = uriA04;
                                    c6j1.A0Z = new VideoDataSource(c45vA00);
                                    VideoPlayerParams videoPlayerParams2 = new VideoPlayerParams(c6j1);
                                    C6J8 c6j8 = new C6J8(c6j9BB3.A01);
                                    c6j8.A03(c6j9BB3);
                                    c6j8.A02 = videoPlayerParams2;
                                    c167327sI.A1M(c6j8.A01());
                                    c167327sI.ChJ(EnumC105054wK.A2H);
                                    c115545c3.A0o(c6i3B6N, playerOriginB6J, videoPlayerParams2, strA00, string, str2, strReplaceFirst, iAhp);
                                    if (c167327sI.A0f) {
                                        C167327sI.A0W(c167327sI);
                                        return;
                                    }
                                    return;
                                } catch (SecurityException e) {
                                    c115545c3.A0n(c6i3B6N, playerOriginB6J, videoPlayerParamsBNR, strA00, e.getMessage(), iAhp);
                                }
                            }
                        } else {
                            str = "Original url does not have 'replica=x' ";
                        }
                    }
                }
                c115545c3.A0n(c6i3B6N, playerOriginB6J, videoPlayerParamsBNR, strA00, str, iAhp);
            }
        } else {
            boolean zA1W = C18O.A1W(enumC51000OiK, EnumC51000OiK.A0c);
            boolean zA1W2 = C18O.A1W(enumC51000OiK, EnumC51000OiK.A02);
            boolean zA1W3 = c167327sI.A1T() ? C18O.A1W(enumC51000OiK, EnumC51000OiK.A1A) : C167327sI.A2g.contains(enumC51000OiK);
            if (enumC51000OiK == EnumC51000OiK.A1A) {
                synchronized (C52419Pn0.class) {
                    c52419Pn0 = C52419Pn0.A01;
                }
                if (c52419Pn0 != null) {
                    synchronized (c52419Pn0) {
                        c52419Pn0.A00.evictAll();
                    }
                }
            }
            boolean zA1W4 = C18O.A1W(enumC51000OiK, EnumC51000OiK.A0y);
            boolean zA1W5 = C18O.A1W(enumC51000OiK, EnumC51000OiK.A1d);
            C115585c8 c115585c8 = c167327sI.A05;
            if (c115585c8.A0S) {
                strA19 = c115585c8.A0A;
            } else {
                strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36875944983003800L);
                c115585c8.A0A = strA19;
                c115585c8.A0S = true;
            }
            List listA00 = C115585c8.A00(strA19);
            if (!listA00.isEmpty()) {
                boolean z2 = listA00.contains(String.valueOf(enumC51000OiK.errorCode));
                if ((zA1W || zA1W2 || zA1W3 || zA1W4 || zA1W5 || z2) && C167327sI.A0r(c167327sI, qxj, c53860QhX, c6jq, c6jp)) {
                    return;
                }
            }
        }
        VideoPlayerParams videoPlayerParamsBNR2 = c167327sI.BNR();
        if (videoPlayerParamsBNR2 != null && videoPlayerParamsBNR2.A1X) {
            z = true;
        }
        if (enumC51000OiK == EnumC51000OiK.A1C && C167327sI.A0m(c167327sI) && z && C18N.A1X(c167327sI.A13, 36314292093526356L)) {
            C167327sI.A0W(c167327sI);
        }
        C167327sI.A0c(c167327sI, c53860QhX);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CKg(EnumC116725e8 enumC116725e8) {
        EnumC116725e8 enumC116725e82;
        Object obj;
        int iA0A;
        Object next;
        EnumC51000OiK enumC51000OiK;
        EnumC116725e8 enumC116725e83 = EnumC116725e8.UNKNOWN;
        if (enumC116725e8 == enumC116725e83 || enumC116725e8 == (enumC116725e82 = EnumC116725e8.IGNORE)) {
            return;
        }
        C167327sI c167327sI = this.A00;
        if (c167327sI.B6N() == C6I3.A0F) {
            Object obj2 = c167327sI.A0X.get();
            if (obj2 == null) {
                obj2 = EnumC105054wK.A2g;
            }
            if (obj2 != EnumC105054wK.A09 || (obj = AbstractC116675e3.A0K.get()) == enumC116725e83 || obj == enumC116725e82) {
                return;
            }
            C115585c8 c115585c8 = c167327sI.A05;
            if (c115585c8.A0i) {
                iA0A = c115585c8.A02;
            } else {
                iA0A = (int) C18N.A0A(C1DO.A09, c115585c8.A4q, 36594470003476720L);
                c115585c8.A02 = iA0A;
                c115585c8.A0i = true;
            }
            Iterator<E> it = C9YQ.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((C9YQ) next).value == iA0A) {
                        break;
                    }
                }
            }
            C9YQ c9yq = (C9YQ) next;
            if (c9yq != null) {
                int iOrdinal = c9yq.ordinal();
                if (iOrdinal == 1) {
                    c167327sI.Cgd(EnumC105054wK.A2S);
                    return;
                }
                if (iOrdinal == 2) {
                    c167327sI.Cgd(EnumC105054wK.A2S);
                    try {
                        int iOrdinal2 = enumC116725e8.ordinal();
                        enumC51000OiK = iOrdinal2 != 2 ? iOrdinal2 != 3 ? EnumC51000OiK.A1Z : EnumC51000OiK.A1M : EnumC51000OiK.A1L;
                    } catch (Exception unused) {
                        enumC51000OiK = EnumC51000OiK.A1Z;
                    }
                    C89L c89l = c167327sI.A08;
                    if (c89l != null) {
                        c89l.CHi(EnumC52206Pfv.A00.A00(enumC51000OiK), enumC51000OiK, true);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CM4(String str) {
        C167327sI c167327sI = this.A00;
        C1734988i c1734988i = c167327sI.A1C;
        if (c1734988i != null) {
            C1734988i.A00(c1734988i);
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A0B = str;
        }
        if (C167327sI.A0m(c167327sI)) {
            AbstractC93754aD.A14(c167327sI.A0o);
            if (C18N.A1X(C1CO.A03(), 72340370390192952L)) {
                InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
                if ((interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.B6O() : null) instanceof SurfaceView) {
                    C167327sI.A0R(c167327sI.B6J(), c167327sI, c167327sI.BNI());
                    c167327sI.A1E.A0A(c167327sI.B6J(), c167327sI.BNI());
                }
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CSl() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CVr() {
        C167327sI c167327sI = this.A00;
        C209639xz c209639xz = c167327sI.A0H;
        if (c209639xz != null) {
            c209639xz.A01(false, c167327sI.Ahp());
        }
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.CVp();
        }
        if (c167327sI.A2A) {
            A4a a4aA00 = A4a.A0G.A00();
            C132016Je c132016Je = c167327sI.A0F;
            synchronized (a4aA00) {
                if (A4a.A0E && c132016Je != null) {
                    if (A4a.A0F) {
                        if (!c132016Je.A01()) {
                            a4aA00.A0A++;
                        }
                    } else if (c132016Je.A01()) {
                        a4aA00.A0A++;
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CWz() {
        QXJ qxj;
        C167327sI c167327sI = this.A00;
        C209639xz c209639xz = c167327sI.A0H;
        if (c209639xz != null) {
            c209639xz.A02(false, c167327sI.Ahp() - c167327sI.A10());
        }
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        if (interfaceC22337AjyA0a != null) {
            if (c209639xz != null) {
                qxj = new QXJ((int) c209639xz.A01, (int) c209639xz.A02, 0, 0, 0, c209639xz.A03, c209639xz.A00, 0L, 0L);
            } else {
                qxj = null;
            }
            interfaceC22337AjyA0a.D4s(qxj);
        }
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.CWx();
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CXM(boolean z) {
        C89L c89l = this.A00.A08;
        if (c89l != null) {
            c89l.CBs(z);
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYX(String str) {
        C89L c89l;
        C02M.A05("GrootPlayerListenerImpl.onSurfaceAvailable", -1018723677);
        try {
            C167327sI c167327sI = this.A00;
            C89L c89l2 = c167327sI.A08;
            if (c89l2 != null) {
                c89l2.CYX(str);
            }
            c167327sI.A1o.set(true);
            if (c167327sI.A05.A08() && c167327sI.A1b.get() && (c89l = c167327sI.A08) != null) {
                c89l.Cdb();
            }
            if (C167327sI.A0k(c167327sI) && c167327sI.A1U.get()) {
                InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
                if (C167327sI.A0q(c167327sI, interfaceC22337AjyA0a, "Unable to grootPlayer.onSurfaceAvailable") && interfaceC22337AjyA0a != null) {
                    EnumC105054wK enumC105054wK = EnumC105054wK.A04;
                    C167327sI.A0Z(c167327sI, interfaceC22337AjyA0a);
                }
            }
            C02M.A00(767331116);
        } catch (Throwable th) {
            C02M.A00(-1257539881);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYe() {
        C167327sI c167327sI = this.A00;
        c167327sI.A0p.post(new AT2(this, c167327sI));
        if (C18N.A1X(c167327sI.A13, 36312995023821060L)) {
            c167327sI.A1b.set(false);
        }
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.CYe();
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYt() {
        boolean zA1V;
        VideoPlayerParams videoPlayerParams;
        C89L c89l;
        C167327sI c167327sI = this.A00;
        AtomicReference atomicReference = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
        if (interfaceC22337AjyA0v != null) {
            int iBND = c167327sI.BND();
            if ((!c167327sI.A1T() && iBND > 0 && iBND < 300000) || C167327sI.A0m(c167327sI)) {
                interfaceC22337AjyA0v.Bfo();
            }
        }
        AtomicBoolean atomicBoolean = c167327sI.A1W;
        if (!atomicBoolean.get() && c167327sI.A1s.incrementAndGet() >= c167327sI.A0m) {
            AbstractC93754aD.A14(c167327sI.A0o);
            C188978vO.A01(c167327sI.A16, AbstractC165627oS.A16(c167327sI), AbstractC165627oS.A17(atomicReference), c167327sI.A17(), "fbgroot_surfaceUpdated", C167327sI.A0F(null, c167327sI, null));
            atomicBoolean.set(true);
        }
        C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
        if (c6j9A0d != null && (videoPlayerParams = c6j9A0d.A03) != null && ((videoPlayerParams.A21 || videoPlayerParams.A1O) && (c89l = c167327sI.A08) != null)) {
            c89l.CYh();
        }
        if (A03()) {
            A29 a29 = (A29) C273418w.A0D(c167327sI.A12);
            if (a29.A01) {
                zA1V = a29.A00;
            } else {
                zA1V = C18N.A1V(C1DO.A09, a29.A0A, 36322160465693290L);
                a29.A00 = zA1V;
                a29.A01 = true;
            }
            if (zA1V) {
                return;
            }
            VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
            String str = videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A0u : null;
            c167327sI.Ahp();
            MutableState mutableState = AbstractC205129oE.A01;
            if (str != null) {
                AbstractC205129oE.A00.get(str);
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CaF(List list) {
        this.A00.A0S = list;
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cb3(List list) {
        C167327sI c167327sI = this.A00;
        AtomicReference atomicReference = c167327sI.A1w;
        List list2 = (List) AbstractC165617oR.A0p(atomicReference);
        if (list != null) {
            if (list.size() == list2.size() && list2.containsAll(list)) {
                return;
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            atomicReference.set(arrayListA0v);
            C89L c89l = c167327sI.A08;
            if (c89l != null) {
                c89l.Bz8(arrayListA0v);
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CdL() {
        Handler handler;
        C167327sI c167327sI = this.A00;
        AbstractC93754aD.A14(c167327sI.A0o);
        AtomicBoolean atomicBoolean = c167327sI.A1X;
        if (atomicBoolean.get() || !C18N.A1X(C1CO.A03(), 72339885074091455L)) {
            Object obj = c167327sI.A0N;
            if (obj != null) {
                c167327sI.A0r.A02(obj);
            }
            atomicBoolean.set(false);
        }
        RunnableC21545AQv runnableC21545AQv = c167327sI.A07;
        if (runnableC21545AQv != null && (handler = c167327sI.A03) != null) {
            handler.removeCallbacks(runnableC21545AQv);
        }
        c167327sI.A0K = false;
        c167327sI.A0O = null;
        c167327sI.A0P = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f3  */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CdU() {
        int i;
        C6JZ c6jz;
        AtomicBoolean atomicBoolean;
        C167327sI c167327sIA04;
        Handler handler;
        String str;
        C167327sI c167327sI = this.A00;
        AtomicInteger atomicInteger = c167327sI.A1r;
        if (atomicInteger.get() == 1) {
            C131276Fw c131276Fw = c167327sI.A1E;
            VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
            c131276Fw.A0G(c167327sI.B6J(), videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A0u : null);
        }
        A01(0);
        C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
        VideoPlayerParams videoPlayerParams = c6j9A0d != null ? c6j9A0d.A03 : null;
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.CL3(null, EnumC189138ve.A05, videoPlayerParams != null ? videoPlayerParams.A0u : null);
        }
        boolean z = false;
        if (videoPlayerParams == null || !videoPlayerParams.A1a) {
            if (!c167327sI.A1U.get()) {
                C115545c3 c115545c3 = c167327sI.A19;
                String strBNI = c167327sI.BNI();
                EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0I;
                EnumC51000OiK enumC51000OiK = EnumC51000OiK.A11;
                c115545c3.A0r(enumC51000OiK, enumC51121OkR, strBNI, "paused auto play");
                C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                if (c115415bo != null && c115415bo.mEnableWarningFromGrootPlayer && (c6jz = c167327sI.A0B) != null) {
                    c6jz.A01(enumC51000OiK, enumC51121OkR, "paused auto play");
                }
                if (!"fb_shorts_viewer".equals(c167327sI.B6J().A01)) {
                    if (videoPlayerParams != null) {
                        if (videoPlayerParams.A27) {
                            AtomicBoolean atomicBoolean2 = c167327sI.A1c;
                            if (!atomicBoolean2.get() && atomicInteger.get() > 100) {
                                C89L c89l2 = c167327sI.A08;
                                if (c89l2 != null) {
                                    c89l2.CHi(EnumC52206Pfv.A0C, EnumC51000OiK.A0O, true);
                                }
                                c167327sI.A0s.A06(new RunnableC21546AQw(c167327sI));
                                atomicBoolean2.set(true);
                            } else if (videoPlayerParams.A26 && (((i = videoPlayerParams.A0D) == -1 || atomicInteger.get() < i + c167327sI.A1q.get()) && !c167327sI.A1m.get())) {
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        AtomicBoolean atomicBoolean3 = c167327sI.A1U;
        if (z) {
            atomicBoolean3.set(false);
            int i2 = (videoPlayerParams == null || !videoPlayerParams.A29) ? 0 : videoPlayerParams.A0M;
            EnumC105054wK enumC105054wK = EnumC105054wK.A09;
            c167327sI.Cub(enumC105054wK, i2);
            c167327sI.ChJ(enumC105054wK);
            atomicInteger.incrementAndGet();
            if (videoPlayerParams != null && (str = videoPlayerParams.A0u) != null) {
                AbstractC93754aD.A14(c167327sI.A0o);
                if (C18N.A1X(C1CO.A03(), 72343205068220108L)) {
                    C207539t6 c207539t6 = (C207539t6) C273418w.A0D(c167327sI.A10);
                    int i3 = atomicInteger.get();
                    ConcurrentHashMap concurrentHashMap = c207539t6.A00;
                    Object obj = concurrentHashMap.get(str);
                    Object obj2 = obj;
                    if (obj == null) {
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        C9HQ c9hq = new C9HQ();
                        c9hq.A00 = str;
                        c9hq.A03 = false;
                        c9hq.A02 = 0;
                        c9hq.A01 = concurrentHashMap2;
                        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, c9hq);
                        obj2 = c9hq;
                        if (objPutIfAbsent != null) {
                            obj2 = objPutIfAbsent;
                        }
                    }
                    ((C9HQ) obj2).A02 = i3 - 1;
                }
            }
        } else {
            atomicBoolean3.set(false);
            C89L c89l3 = c167327sI.A08;
            if (c89l3 != null) {
                c89l3.CL3(null, EnumC189138ve.A07, videoPlayerParams != null ? videoPlayerParams.A0u : null);
            }
            InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
            if (C167327sI.A0q(c167327sI, interfaceC22337AjyA0a, "Unable to grootPlayer.onVideoComplete")) {
                if (interfaceC22337AjyA0a != null) {
                    interfaceC22337AjyA0a.Cge(null);
                }
                c167327sI.A1H(EnumC105054wK.A24);
                if (videoPlayerParams != null && videoPlayerParams.A1y && interfaceC22337AjyA0a != null) {
                    interfaceC22337AjyA0a.Cud(0);
                }
            }
            c167327sI.A1f.set(true);
            C167327sI.A0X(c167327sI);
        }
        AnonymousClass893 anonymousClass893 = c167327sI.A06;
        if (anonymousClass893 != null) {
            anonymousClass893.A01.set(false);
        }
        C1734988i c1734988i = c167327sI.A1C;
        if (c1734988i != null && (videoPlayerParams == null || !videoPlayerParams.A1a)) {
            C1734988i.A00(c1734988i);
        }
        RunnableC21545AQv runnableC21545AQv = c167327sI.A07;
        if (runnableC21545AQv != null && (handler = c167327sI.A03) != null) {
            handler.removeCallbacks(runnableC21545AQv);
        }
        c167327sI.A0K = false;
        C6JZ c6jz2 = c167327sI.A0B;
        if (c6jz2 != null) {
            c6jz2.A00();
        }
        C0M4 c0m4 = c167327sI.A12.A00;
        if (((A29) c0m4.get()).A01() && ((A29) c0m4.get()).A00()) {
            String strBNI2 = c167327sI.BNI();
            View viewBNl = c167327sI.BNl();
            MutableState mutableState = AbstractC205129oE.A01;
            if (strBNI2 != null) {
                if (viewBNl != null) {
                    viewBNl.hashCode();
                }
                AbstractC205129oE.A00.get(strBNI2);
            }
        }
        if (C18N.A1X(c167327sI.A13, 36312995035421034L) && videoPlayerParams != null && videoPlayerParams.A1X) {
            C4GG c4ggA0e = C18N.A0e(c167327sI.A1E.A0B());
            while (c4ggA0e.hasNext()) {
                C167227rv c167227rv = (C167227rv) c4ggA0e.next();
                C167327sI c167327sIA042 = c167227rv.A04();
                if (c167327sIA042 != null && (atomicBoolean = c167327sIA042.A0T) != null && atomicBoolean.getAndSet(false) && (c167327sIA04 = c167227rv.A04()) != null) {
                    c167327sIA04.ChJ(EnumC105054wK.A07);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0093 A[Catch: all -> 0x011d, TryCatch #1 {, blocks: (B:30:0x0075, B:33:0x007b, B:35:0x007f, B:37:0x0085, B:39:0x0093, B:41:0x00ad, B:42:0x00b2, B:44:0x00cf, B:46:0x00da, B:48:0x00de, B:57:0x00fa, B:58:0x00fb, B:63:0x011c, B:62:0x0118, B:50:0x00e0), top: B:83:0x0075 }] */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cdg(long j, boolean z) {
        Pair pair;
        Pair pairCreate;
        Handler handler;
        if (z) {
            this.A00.Cgd(EnumC105054wK.A1l);
        }
        C167327sI c167327sI = this.A00;
        String strBNI = c167327sI.BNI();
        C6J9 c6j9BB3 = c167327sI.BB3();
        if (c6j9BB3 == null || !c6j9BB3.A04() || strBNI == null || c167327sI.B6J() == null) {
            A01((int) j);
        } else {
            c167327sI.A1E.A0L(strBNI, (int) j, c167327sI.A0z(), c167327sI.A0y(), AnonymousClass001.A1U(AbstractC165617oR.A0p(c167327sI.A1t)));
        }
        C1734988i c1734988i = c167327sI.A1C;
        if (c1734988i != null) {
            C1734988i.A00(c1734988i);
        }
        Runnable runnable = c167327sI.A1R;
        if (runnable != null) {
            c167327sI.A0p.removeCallbacks(runnable);
        }
        RunnableC21545AQv runnableC21545AQv = c167327sI.A07;
        if (runnableC21545AQv != null && (handler = c167327sI.A03) != null) {
            handler.removeCallbacks(runnableC21545AQv);
        }
        c167327sI.A0K = false;
        if (c167327sI.A2A) {
            A4a a4aA00 = A4a.A0G.A00();
            C132016Je c132016Je = c167327sI.A0F;
            synchronized (a4aA00) {
                if (A4a.A0E && c132016Je != null) {
                    if (A4a.A0F) {
                        if (!c132016Je.A01()) {
                            String str = c132016Je.A0R.A0K;
                            LruCache lruCache = a4aA00.A06;
                            pair = (Pair) lruCache.get(str);
                            if (pair != null) {
                                int i = a4aA00.A00;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                Object obj = pair.first;
                                C24750yX.A0B(obj);
                                int iA07 = i + ((int) (jElapsedRealtime - AnonymousClass001.A07(obj)));
                                a4aA00.A00 = iA07;
                                if (iA07 > A4a.A0C * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                                    A4a.A00(a4aA00, 0L);
                                }
                                lruCache.put(str, Pair.create(pair.first, Long.valueOf(SystemClock.elapsedRealtime())));
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                long j2 = a4aA00.A0B;
                                if (j2 == -1 || jElapsedRealtime2 - j2 > A4a.A0D * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                                    C48185MvW c48185MvW = a4aA00.A04;
                                    if (c48185MvW == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    synchronized (c48185MvW) {
                                        try {
                                            C48385N1x c48385N1x = c48185MvW.A07;
                                            synchronized (A0E.A00) {
                                            }
                                            A0E.A01.set(c48385N1x);
                                            pairCreate = Pair.create(c48385N1x, null);
                                            C24750yX.A0C(pairCreate);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    a4aA00.A03 = (C48385N1x) pairCreate.first;
                                    a4aA00.A0B = jElapsedRealtime2;
                                    A4a.A00(a4aA00, A4a.A0C * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                    a4aA00.A08.clear();
                                    a4aA00.A0A = 0;
                                    a4aA00.A00 = 0;
                                }
                            }
                        }
                    } else if (c132016Je.A01()) {
                        String str2 = c132016Je.A0R.A0K;
                        LruCache lruCache2 = a4aA00.A06;
                        pair = (Pair) lruCache2.get(str2);
                        if (pair != null) {
                        }
                    }
                }
            }
        }
        C6JZ c6jz = c167327sI.A0B;
        if (c6jz != null) {
            c6jz.A00();
        }
        C0M4 c0m4 = c167327sI.A12.A00;
        if (((A29) c0m4.get()).A01() && ((A29) c0m4.get()).A00()) {
            View viewBNl = c167327sI.BNl();
            MutableState mutableState = AbstractC205129oE.A01;
            if (strBNI != null) {
                if (viewBNl != null) {
                    viewBNl.hashCode();
                }
                AbstractC205129oE.A00.get(strBNI);
            }
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdi() {
        C167327sI c167327sI = this.A00;
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.Bn7();
        }
        if (C167327sI.A0m(c167327sI) && c167327sI.BNI() != null && c167327sI.B6J() != null) {
            C167327sI.A0R(c167327sI.B6J(), c167327sI, c167327sI.BNI());
            InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
            if (interfaceC22337AjyA0a != null && c167327sI.A04 != null) {
                interfaceC22337AjyA0a.B6O();
            }
        }
        c167327sI.A1C();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdl() {
        this.A00.A0e = true;
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdq(int i, int i2, float f) {
        C167327sI c167327sI = this.A00;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        C89L c89l = c167327sI.A08;
        if (c89l != null) {
            c89l.Cdr(i, i2, c167327sI.A1k.get(), c167327sI.A1l.get());
        }
        c167327sI.A0s.A06(new RunnableC21645AUr(c167327sI, f, i, i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023c A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0261 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0271 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f2 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0304 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0321 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0363 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0375 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d0 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ed A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fd A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x041d A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x043a A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0467 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0475 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a5 A[Catch: all -> 0x04c6, TryCatch #1 {all -> 0x04c6, blocks: (B:209:0x0486, B:212:0x048c, B:214:0x0490, B:216:0x0496, B:218:0x04a5, B:219:0x04bf), top: B:245:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04e3 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0512 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018d A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a0 A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba A[Catch: all -> 0x0537, TryCatch #2 {all -> 0x0537, blocks: (B:3:0x0009, B:5:0x001c, B:6:0x0040, B:8:0x0052, B:14:0x006d, B:16:0x0075, B:17:0x007c, B:19:0x0084, B:21:0x008e, B:22:0x0090, B:24:0x0094, B:26:0x00a7, B:27:0x00ab, B:29:0x00bc, B:30:0x00c4, B:32:0x00c8, B:34:0x00cc, B:40:0x00dd, B:42:0x00f6, B:44:0x00fc, B:46:0x010f, B:47:0x012d, B:55:0x0154, B:224:0x04c8, B:56:0x0155, B:68:0x0187, B:70:0x018d, B:71:0x0194, B:73:0x01a0, B:74:0x01b0, B:76:0x01ba, B:78:0x01c3, B:80:0x01c9, B:82:0x01cd, B:84:0x01d5, B:85:0x01dc, B:90:0x01e6, B:91:0x01e8, B:93:0x01ff, B:95:0x0203, B:97:0x020f, B:98:0x0221, B:102:0x0228, B:104:0x022c, B:107:0x023c, B:109:0x0241, B:111:0x024a, B:113:0x024e, B:117:0x0261, B:121:0x0271, B:125:0x027f, B:128:0x0290, B:106:0x0236, B:131:0x02f2, B:133:0x02fa, B:134:0x0300, B:136:0x0304, B:138:0x030c, B:140:0x0310, B:141:0x0312, B:142:0x0317, B:145:0x0321, B:146:0x032d, B:149:0x0335, B:150:0x0358, B:151:0x035b, B:153:0x0363, B:154:0x0366, B:156:0x0375, B:158:0x037d, B:160:0x0383, B:162:0x038a, B:163:0x038d, B:166:0x039f, B:168:0x03ad, B:171:0x03bd, B:173:0x03c3, B:174:0x03ca, B:176:0x03d0, B:177:0x03d8, B:180:0x03e0, B:182:0x03ed, B:183:0x03f3, B:185:0x03fd, B:187:0x0403, B:189:0x041d, B:191:0x0428, B:192:0x042f, B:194:0x0433, B:195:0x0436, B:197:0x043a, B:199:0x0442, B:201:0x0455, B:202:0x0458, B:204:0x0467, B:205:0x046e, B:207:0x0475, B:208:0x0485, B:225:0x04c9, B:226:0x04ca, B:228:0x04e3, B:229:0x0502, B:231:0x0512, B:233:0x051e, B:236:0x0528, B:237:0x052b, B:10:0x0061, B:12:0x0065, B:13:0x006a), top: B:247:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e1  */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cdx(C6JP c6jp, String str, String str2, boolean z) {
        int i;
        C6J9 c6j9;
        InterfaceC22337Ajy interfaceC22337AjyA0v;
        C1734988i c1734988i;
        C188798v6 c188798v6A0Y;
        C89L c89l;
        C209639xz c209639xz;
        InterfaceC22337Ajy interfaceC22337AjyA0v2;
        Double d;
        final String strValueOf;
        AnonymousClass893 anonymousClass893;
        C0M4 c0m4;
        String str3;
        double dDoubleValue;
        VideoPlayerParams videoPlayerParams;
        boolean z2;
        boolean zA1V;
        Runnable runnable;
        C206419qh c206419qh;
        C02M.A05("GrootPlayerListenerImpl.onVideoStartedPlaying", -1481964855);
        try {
            final C167327sI c167327sI = this.A00;
            if (C18N.A1X(c167327sI.A13, 36324432502937146L)) {
                C1735988t c1735988t = c167327sI.A1H;
                AtomicBoolean atomicBoolean = c167327sI.A1a;
                boolean z3 = atomicBoolean.get();
                C6Jh c6Jh = new C6Jh();
                c6Jh.A03("is_auto_advanced", Boolean.valueOf(z3));
                c1735988t.A01(c6Jh);
                c167327sI.A19.A0l.set(atomicBoolean.get());
            }
            Context context = c167327sI.A0o;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
            AtomicBoolean atomicBoolean2 = c167327sI.A1X;
            if (atomicBoolean2.get() || !C18N.A1X(C1CO.A03(), 72339885074091455L)) {
                Object obj = c167327sI.A0N;
                if (obj != null) {
                    c167327sI.A0r.A02(obj);
                }
                atomicBoolean2.set(false);
            }
            if (!c167327sI.A1U.get()) {
                C18960nH.A0F("FbGrootPlayer", "FbGrootPlayer received play when not expected. Skipping processing.");
            }
            if (c167327sI.B6N() == C6I3.A02) {
                EnumC105054wK enumC105054wK = (EnumC105054wK) c167327sI.A0X.get();
                if (enumC105054wK == null) {
                    enumC105054wK = EnumC105054wK.A2g;
                }
                if (enumC105054wK == EnumC105054wK.A0B) {
                    String strBNI = c167327sI.BNI();
                    C131276Fw c131276Fw = c167327sI.A1E;
                    C24750yX.A0G(fbUserSessionA0M, 0);
                    C206399qf c206399qf = (C206399qf) C273418w.A0D(c131276Fw.A09);
                    int iHashCode = strBNI != null ? strBNI.hashCode() : 0;
                    C0M4 c0m42 = c206399qf.A00.A00;
                    if (C18N.A0W(c0m42).isMarkerOn(1903291, iHashCode)) {
                        C18N.A0W(c0m42).markerEnd(1903291, iHashCode, (short) 2);
                    }
                }
            }
            C132016Je c132016Je = c167327sI.A0F;
            if (c132016Je != null && (c206419qh = c167327sI.A1A) != null) {
                C131986Jb c131986Jb = c132016Je.A0R;
                String str4 = c131986Jb.A0K;
                String str5 = c131986Jb.A0C;
                String str6 = c131986Jb.A0D;
                if (str4 != null && str5 != null && str6 != null) {
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    C207599tC c207599tC = (C207599tC) C273418w.A0D(c206419qh.A00);
                    C9YB c9ybA00 = AbstractC202079iM.A00(str5, str6);
                    if (c9ybA00 == C9YB.A04 && str4.length() != 0) {
                        C200149dH c200149dH = c207599tC.A00;
                        String string = c9ybA00.toString();
                        C24750yX.A0G(string, 1);
                        Map map = c200149dH.A02;
                        C200159dI c200159dI = (C200159dI) map.get(string);
                        if (c200159dI == null) {
                            C199809cQ c199809cQ = c200149dH.A01;
                            InterfaceC21873Abs interfaceC21873Abs = c200149dH.A00.A00;
                            C18O.A1L(c199809cQ, 1, interfaceC21873Abs);
                            c200159dI = new C200159dI();
                            c200159dI.A02 = new LinkedList();
                            c200159dI.A00 = c199809cQ;
                            c200159dI.A01 = interfaceC21873Abs;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            map.put(string, c200159dI);
                        }
                        synchronized (c200159dI) {
                            try {
                                List list = c200159dI.A02;
                                Iterator it = AbstractC16250gj.A1J(list).iterator();
                                if (it.hasNext()) {
                                    list.get(AnonymousClass001.A01(it.next()));
                                    throw AnonymousClass001.A0R("getPrefetchable");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            }
            C1735288l c1735288l = c167327sI.A1K;
            AtomicBoolean atomicBoolean3 = c1735288l.A00;
            atomicBoolean3.set(false);
            float fA0w = c167327sI.A0w();
            float f = ((C105724xx) c167327sI.A0x.get()).A00;
            boolean zA0n = C167327sI.A0n(c167327sI);
            boolean z4 = true;
            if (!zA0n) {
                if (fA0w <= 0.0f) {
                }
                i = Integer.MIN_VALUE;
                if (atomicBoolean3.getAndSet(z4) != z4) {
                }
                AtomicReference atomicReference = c167327sI.A27;
                c6j9 = (C6J9) atomicReference.get();
                if (c6j9 != null) {
                }
                AtomicReference atomicReference2 = c167327sI.A1z;
                interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference2);
                if (interfaceC22337AjyA0v != null) {
                }
                c1734988i = c167327sI.A1C;
                if (c1734988i != null) {
                }
                c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
                if (c188798v6A0Y != null) {
                }
                c89l = c167327sI.A08;
                if (c89l != null) {
                }
                c167327sI.A1C();
                c209639xz = c167327sI.A0H;
                if (c209639xz != null) {
                }
                interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference2);
                if (interfaceC22337AjyA0v2 != null) {
                }
                if (c167327sI.A1g.compareAndSet(false, true)) {
                }
                if (C18N.A1X(C1CO.A08(), 36314292093919574L)) {
                }
                PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
                if (c167327sI.B6N() == C6I3.A09) {
                    c167327sI.A1I(EnumC105054wK.A24, 1.0f);
                }
                C6J9 c6j9BB3 = c167327sI.BB3();
                if (c6j9BB3 != null) {
                }
                if (C167327sI.A0m(c167327sI)) {
                    dDoubleValue = d.doubleValue();
                    if (dDoubleValue > 9.999999747378752E-5d) {
                    }
                }
                strValueOf = String.valueOf(c167327sI.BNI());
                if (interfaceC22337AjyA0v != null) {
                    C1BN.A06((InterfaceC90234Iy) C273318u.A05(context, 65552));
                    if (C18N.A1X(C1CO.A03(), 72343205068154571L)) {
                    }
                }
                anonymousClass893 = c167327sI.A06;
                if (anonymousClass893 != null) {
                }
                c167327sI.A1h.set(z);
                if (C18O.A1Y(c167327sI.A0K, true)) {
                }
                C167327sI.A0V(c167327sI);
                if (c167327sI.A2A) {
                }
                c167327sI.A0O = str;
                c167327sI.A0P = str2;
                if (C18N.A1X(C103434sb.A01(c167327sI.A14), 36323131130859469L)) {
                }
                c0m4 = c167327sI.A12.A00;
                if (((A29) c0m4.get()).A01()) {
                    View viewBNl = c167327sI.BNl();
                    MutableState mutableState = AbstractC205129oE.A01;
                    if (strValueOf != null) {
                    }
                }
                C02M.A00(-2039193718);
            }
            if (fA0w <= 0.0f || f <= 0.0f) {
            }
            i = 2;
            if (atomicBoolean3.getAndSet(z4) != z4) {
                c1735288l.A01(AbstractC165647oU.A0J(i, z4));
            }
            AtomicReference atomicReference3 = c167327sI.A27;
            c6j9 = (C6J9) atomicReference3.get();
            if (c6j9 != null) {
                String strA03 = c6j9.A03();
                c167327sI.A1O(AnonymousClass001.A0w());
                c167327sI.A1E.A0I(strA03);
            }
            AtomicReference atomicReference22 = c167327sI.A1z;
            interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference22);
            if (interfaceC22337AjyA0v != null) {
                interfaceC22337AjyA0v.B6O();
                if ((interfaceC22337AjyA0v.B6O() == null || interfaceC22337AjyA0v.BcQ()) && (runnable = c167327sI.A1R) != null && !c167327sI.A1W.get()) {
                    c167327sI.A0p.postDelayed(runnable, 3000L);
                }
            }
            c1734988i = c167327sI.A1C;
            if (c1734988i != null) {
                VideoPlayerParams videoPlayerParams2 = c6j9 != null ? c6j9.A03 : null;
                C24750yX.A0G(fbUserSessionA0M, 0);
                InterfaceC76673fl interfaceC76673fl = c1734988i.A04.A00.A00;
                Integer num = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSessionA0M, 148503);
                VideoPlayerParams videoPlayerParams3 = c1734988i.A01;
                if (videoPlayerParams3 == null) {
                    C1734988i.A00(c1734988i);
                    if (videoPlayerParams2 != null) {
                        PlayerOrigin playerOriginB6J = c167327sI.B6J();
                        if (videoPlayerParams2.A1i && videoPlayerParams2.A1a) {
                            z2 = true;
                            if (!C18N.A1X(C1CO.A08(), 36326567102274723L)) {
                            }
                            if (playerOriginB6J == null) {
                            }
                        } else {
                            z2 = false;
                            if (playerOriginB6J == null) {
                                String str7 = playerOriginB6J.A00;
                                C24750yX.A0G(str7, 0);
                                if (!AbstractC204799nh.A00.contains(str7) || z2) {
                                    C273418w.A0G(c1734988i.A06);
                                    boolean z5 = videoPlayerParams2.A1a;
                                    String str8 = videoPlayerParams2.A0o;
                                    boolean z6 = str8 != null;
                                    if (z5 || C18N.A1X(C1CO.A08(), 36311015025346584L) || z6) {
                                        c1734988i.A01 = videoPlayerParams2;
                                        c1734988i.A03 = AbstractC93734aB.A1C(c167327sI);
                                        P5A p5a = (P5A) c29931Lm.get();
                                        String str9 = videoPlayerParams2.A0u;
                                        C1735088j c1735088j = c1734988i.A07;
                                        C18O.A1M(str9, 0, c1735088j);
                                        C200529er c200529er = new C200529er();
                                        c200529er.A03 = AbstractC93734aB.A1C(p5a);
                                        c200529er.A02 = AbstractC93734aB.A1C(c1735088j);
                                        String hexString = Integer.toHexString(QOH.A05.nextInt());
                                        C24750yX.A0C(hexString);
                                        C52700Prs c52700Prs = new C52700Prs();
                                        c52700Prs.A07 = str9;
                                        c52700Prs.A04 = hexString;
                                        c52700Prs.A08 = z5;
                                        c52700Prs.A03 = str8;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c200529er.A01 = c52700Prs;
                                        c200529er.A04 = AbstractC93734aB.A1C(c1734988i);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC93754aD.A0z(p5a.A03).execute(new AT0(p5a, c200529er));
                                        c1734988i.A00 = c200529er;
                                    }
                                }
                            }
                        }
                    }
                } else if (!videoPlayerParams3.A1a) {
                    C119055j4 c119055j4 = (C119055j4) C273418w.A0D(c1734988i.A05);
                    if (c119055j4.A01) {
                        zA1V = c119055j4.A00;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36319849772760791L);
                        c119055j4.A00 = zA1V;
                        c119055j4.A01 = true;
                    }
                    if (!zA1V) {
                        if (videoPlayerParams2 == null || c1734988i.A00 == null || !C24750yX.areEqual(videoPlayerParams3.A0u, videoPlayerParams2.A0u)) {
                        }
                    }
                }
            }
            c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
            if (c188798v6A0Y != null) {
                String str10 = c6jp.A0e;
                if (!TextUtils.isEmpty(str10)) {
                    c188798v6A0Y.A08 = str10;
                    c188798v6A0Y.A0B = c6jp.A0j;
                }
            }
            c89l = c167327sI.A08;
            if (c89l != null) {
                C6J9 c6j92 = (C6J9) atomicReference3.get();
                c89l.CL3(null, EnumC189138ve.A08, (c6j92 == null || (videoPlayerParams = c6j92.A03) == null) ? null : videoPlayerParams.A0u);
            }
            c167327sI.A1C();
            c209639xz = c167327sI.A0H;
            if (c209639xz != null) {
                c209639xz.A02(true, c167327sI.Ahp() - c167327sI.A10());
            }
            interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference22);
            if (interfaceC22337AjyA0v2 != null) {
                interfaceC22337AjyA0v2.D4s(c209639xz != null ? new QXJ((int) c209639xz.A01, (int) c209639xz.A02, 0, 0, 0, c209639xz.A03, c209639xz.A00, 0L, 0L) : null);
            }
            if (c167327sI.A1g.compareAndSet(false, true)) {
                C167327sI.A0T(c167327sI);
            }
            if (C18N.A1X(C1CO.A08(), 36314292093919574L)) {
                AtomicBoolean atomicBoolean4 = c167327sI.A1Z;
                if (!atomicBoolean4.get() && c167327sI.A1V()) {
                    atomicBoolean4.set(true);
                    C89L c89l2 = c167327sI.A08;
                    if (c89l2 != null) {
                        c89l2.Cdb();
                    }
                }
            }
            PlayerOrigin playerOrigin2 = (PlayerOrigin) c167327sI.A22.get();
            if (c167327sI.B6N() == C6I3.A09 && playerOrigin2 != null && !C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin2.A00) && !"instant_shopping".equals(c167327sI.B6J().A01) && (c6j9 == null || C167327sI.A0u(c167327sI, c6j9))) {
                c167327sI.A1I(EnumC105054wK.A24, 1.0f);
            }
            C6J9 c6j9BB32 = c167327sI.BB3();
            d = c6j9BB32 != null ? (Double) c6j9BB32.A02("NormalizedLinearVolume") : null;
            if (C167327sI.A0m(c167327sI) && d != null) {
                dDoubleValue = d.doubleValue();
                if (dDoubleValue > 9.999999747378752E-5d) {
                    c167327sI.A1I(EnumC105054wK.A24, (float) dDoubleValue);
                }
            }
            strValueOf = String.valueOf(c167327sI.BNI());
            if (interfaceC22337AjyA0v != null && strValueOf.length() > 0) {
                C1BN.A06((InterfaceC90234Iy) C273318u.A05(context, 65552));
                if (C18N.A1X(C1CO.A03(), 72343205068154571L)) {
                    final int iAkm = (int) (interfaceC22337AjyA0v.Akm() * 0.25d);
                    if (iAkm > 0) {
                        c167327sI.A0G = new AbstractRunnableC21667AVn(strValueOf, iAkm) { // from class: X.9V7
                            public static final String __redex_internal_original_name = "FbGrootPlayer$GrootPlayerListenerImpl$onVideoStartedPlaying$3";
                            public final /* synthetic */ String A01;

                            {
                                super.A00 = iAkm;
                                super.A01 = C0RG.A01;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C207539t6 c207539t6 = (C207539t6) C273418w.A0D(this.A00.A10);
                                String str11 = this.A01;
                                ConcurrentHashMap concurrentHashMap = c207539t6.A00;
                                Object obj2 = concurrentHashMap.get(str11);
                                Object obj3 = obj2;
                                if (obj2 == null) {
                                    ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                                    C9HQ c9hq = new C9HQ();
                                    c9hq.A00 = str11;
                                    c9hq.A03 = false;
                                    c9hq.A02 = 0;
                                    c9hq.A01 = concurrentHashMap2;
                                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str11, c9hq);
                                    obj3 = c9hq;
                                    if (objPutIfAbsent != null) {
                                        obj3 = objPutIfAbsent;
                                    }
                                }
                                ((C9HQ) obj3).A03 = true;
                            }
                        };
                    }
                    AbstractRunnableC21667AVn abstractRunnableC21667AVn = c167327sI.A0G;
                    if (abstractRunnableC21667AVn != null) {
                        c167327sI.A1N(abstractRunnableC21667AVn);
                    }
                }
            }
            anonymousClass893 = c167327sI.A06;
            if (anonymousClass893 != null) {
                AtomicBoolean atomicBoolean5 = anonymousClass893.A01;
                if (!atomicBoolean5.get()) {
                    atomicBoolean5.set(true);
                    anonymousClass893.A00.set(true);
                    C167327sI c167327sI2 = anonymousClass893.A02;
                    c167327sI2.A1i.set(true);
                    C89L c89l3 = c167327sI2.A08;
                    if (c89l3 != null) {
                        c89l3.C6A();
                    }
                }
            }
            c167327sI.A1h.set(z);
            if (C18O.A1Y(c167327sI.A0K, true)) {
                A02(this, 1500);
            }
            C167327sI.A0V(c167327sI);
            if (c167327sI.A2A) {
                A4a a4aA00 = A4a.A0G.A00();
                C132016Je c132016Je2 = c167327sI.A0F;
                int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - c6jp.A0M);
                synchronized (a4aA00) {
                    try {
                        if (A4a.A0E && c132016Je2 != null) {
                            if (A4a.A0F) {
                                if (!c132016Je2.A01()) {
                                    a4aA00.A08.add(Integer.valueOf(iElapsedRealtime));
                                    str3 = c132016Je2.A0R.A0K;
                                    if (str3 != null) {
                                        a4aA00.A06.put(str3, Pair.create(Long.valueOf(SystemClock.elapsedRealtime()), -1L));
                                        a4aA00.A05 = str3;
                                    }
                                }
                            } else if (c132016Je2.A01()) {
                                a4aA00.A08.add(Integer.valueOf(iElapsedRealtime));
                                str3 = c132016Je2.A0R.A0K;
                                if (str3 != null) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            c167327sI.A0O = str;
            c167327sI.A0P = str2;
            if (C18N.A1X(C103434sb.A01(c167327sI.A14), 36323131130859469L)) {
                C1736088u c1736088u = c167327sI.A1G;
                String strA0A = ((C55592e6) c167327sI.A0v.get()).A0A();
                C6Jh c6Jh2 = new C6Jh();
                c6Jh2.A07(AbstractC76793hO.A00(23), strA0A);
                c1736088u.A01(c6Jh2);
            }
            c0m4 = c167327sI.A12.A00;
            if (((A29) c0m4.get()).A01() && ((A29) c0m4.get()).A00()) {
                View viewBNl2 = c167327sI.BNl();
                MutableState mutableState2 = AbstractC205129oE.A01;
                if (strValueOf != null) {
                    if (viewBNl2 != null) {
                        viewBNl2.hashCode();
                    }
                    AbstractC205129oE.A00.get(strValueOf);
                }
            }
            C02M.A00(-2039193718);
            z4 = false;
            if (zA0n) {
                i = 2;
                if (atomicBoolean3.getAndSet(z4) != z4) {
                }
                AtomicReference atomicReference32 = c167327sI.A27;
                c6j9 = (C6J9) atomicReference32.get();
                if (c6j9 != null) {
                }
                AtomicReference atomicReference222 = c167327sI.A1z;
                interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference222);
                if (interfaceC22337AjyA0v != null) {
                }
                c1734988i = c167327sI.A1C;
                if (c1734988i != null) {
                }
                c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
                if (c188798v6A0Y != null) {
                }
                c89l = c167327sI.A08;
                if (c89l != null) {
                }
                c167327sI.A1C();
                c209639xz = c167327sI.A0H;
                if (c209639xz != null) {
                }
                interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference222);
                if (interfaceC22337AjyA0v2 != null) {
                }
                if (c167327sI.A1g.compareAndSet(false, true)) {
                }
                if (C18N.A1X(C1CO.A08(), 36314292093919574L)) {
                }
                PlayerOrigin playerOrigin22 = (PlayerOrigin) c167327sI.A22.get();
                if (c167327sI.B6N() == C6I3.A09) {
                }
                C6J9 c6j9BB322 = c167327sI.BB3();
                if (c6j9BB322 != null) {
                }
                if (C167327sI.A0m(c167327sI)) {
                }
                strValueOf = String.valueOf(c167327sI.BNI());
                if (interfaceC22337AjyA0v != null) {
                }
                anonymousClass893 = c167327sI.A06;
                if (anonymousClass893 != null) {
                }
                c167327sI.A1h.set(z);
                if (C18O.A1Y(c167327sI.A0K, true)) {
                }
                C167327sI.A0V(c167327sI);
                if (c167327sI.A2A) {
                }
                c167327sI.A0O = str;
                c167327sI.A0P = str2;
                if (C18N.A1X(C103434sb.A01(c167327sI.A14), 36323131130859469L)) {
                }
                c0m4 = c167327sI.A12.A00;
                if (((A29) c0m4.get()).A01()) {
                }
                C02M.A00(-2039193718);
            }
            i = Integer.MIN_VALUE;
            if (atomicBoolean3.getAndSet(z4) != z4) {
            }
            AtomicReference atomicReference322 = c167327sI.A27;
            c6j9 = (C6J9) atomicReference322.get();
            if (c6j9 != null) {
            }
            AtomicReference atomicReference2222 = c167327sI.A1z;
            interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference2222);
            if (interfaceC22337AjyA0v != null) {
            }
            c1734988i = c167327sI.A1C;
            if (c1734988i != null) {
            }
            c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
            if (c188798v6A0Y != null) {
            }
            c89l = c167327sI.A08;
            if (c89l != null) {
            }
            c167327sI.A1C();
            c209639xz = c167327sI.A0H;
            if (c209639xz != null) {
            }
            interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference2222);
            if (interfaceC22337AjyA0v2 != null) {
            }
            if (c167327sI.A1g.compareAndSet(false, true)) {
            }
            if (C18N.A1X(C1CO.A08(), 36314292093919574L)) {
            }
            PlayerOrigin playerOrigin222 = (PlayerOrigin) c167327sI.A22.get();
            if (c167327sI.B6N() == C6I3.A09) {
            }
            C6J9 c6j9BB3222 = c167327sI.BB3();
            if (c6j9BB3222 != null) {
            }
            if (C167327sI.A0m(c167327sI)) {
            }
            strValueOf = String.valueOf(c167327sI.BNI());
            if (interfaceC22337AjyA0v != null) {
            }
            anonymousClass893 = c167327sI.A06;
            if (anonymousClass893 != null) {
            }
            c167327sI.A1h.set(z);
            if (C18O.A1Y(c167327sI.A0K, true)) {
            }
            C167327sI.A0V(c167327sI);
            if (c167327sI.A2A) {
            }
            c167327sI.A0O = str;
            c167327sI.A0P = str2;
            if (C18N.A1X(C103434sb.A01(c167327sI.A14), 36323131130859469L)) {
            }
            c0m4 = c167327sI.A12.A00;
            if (((A29) c0m4.get()).A01()) {
            }
            C02M.A00(-2039193718);
        } catch (Throwable th3) {
            C02M.A00(1906691052);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC56030Ruc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cei(C53860QhX c53860QhX) {
        InterfaceC22337Ajy interfaceC22337AjyA0a;
        C6JP c6jpBDK;
        C6JQ c6jq;
        C167327sI c167327sI = this.A00;
        String str = c53860QhX.A02;
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        if (enumC51000OiK == EnumC51000OiK.A1P) {
            interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
            if (interfaceC22337AjyA0a != null && (c6jpBDK = interfaceC22337AjyA0a.BDK()) != null) {
                c6jq = C6JQ.A0D;
                C24750yX.A0D(c6jq);
                if (C167327sI.A0r(c167327sI, QXJ.A09, c53860QhX, c6jq, c6jpBDK)) {
                    return;
                }
            }
        } else {
            int iA08 = C18N.A08(c167327sI.A13, 36594470009964795L);
            if (iA08 > 0) {
                C24750yX.A0F(str);
                if (AbstractC18130li.A0V(str, "dav1dYuvSurfaceRender failed to set dataspace", false)) {
                    AtomicInteger atomicInteger = c167327sI.A1p;
                    if (atomicInteger.get() >= 0 && atomicInteger.incrementAndGet() >= iA08) {
                        atomicInteger.set(-1);
                        interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
                        if (interfaceC22337AjyA0a != null) {
                            c6jq = C6JQ.A0D;
                            C24750yX.A0D(c6jq);
                            if (C167327sI.A0r(c167327sI, QXJ.A09, c53860QhX, c6jq, c6jpBDK)) {
                            }
                        }
                    }
                }
            }
        }
        if (enumC51000OiK == EnumC51000OiK.A04) {
            c167327sI.A0K = AnonymousClass001.A0K();
            if (c167327sI.B6L() == C6IX.A08) {
                A02(this, 750);
                return;
            }
            return;
        }
        C6G0 c6g0 = c167327sI.A1Q;
        String strA0b = AbstractC10760Rg.A0b(c53860QhX.A01.name(), enumC51000OiK.name(), ':');
        C24750yX.A0B(str);
        String strBNI = c167327sI.BNI();
        C24750yX.A0G(strA0b, 0);
        c6g0.A00.DBJ(strA0b, str, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        C6G0.A01(c6g0, strA0b, str, strBNI);
    }
}
