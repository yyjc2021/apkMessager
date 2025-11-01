package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes5.dex */
public final class AOX implements C4LW {

    /* renamed from: $t */
    public final int f831$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public AOX(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f831$t = i;
        this.A00 = obj5;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A04 = obj4;
        this.A01 = obj;
    }

    public static C0NH A00(AOX aox) {
        ((DialogStateData) aox.A02).A06 = ((Context) aox.A01).getResources().getString(2132031360);
        return (C0NH) ((JX0) aox.A00).A00.get();
    }

    public static String A01(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, AbstractC09640Lv abstractC09640Lv, C53860QhX c53860QhX, String str) {
        abstractC09640Lv.A07("name", "error_recovery_complete");
        abstractC09640Lv.A07("type", "error_recovery_complete");
        abstractC09640Lv.A01(anonymousClass088, "recovery_cause");
        abstractC09640Lv.A01(anonymousClass0882, "recovery_status");
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        abstractC09640Lv.A07("code", enumC51000OiK.toString());
        abstractC09640Lv.A07("error", enumC51000OiK.name());
        abstractC09640Lv.A07("cdn_expired_media_url", str);
        return "error";
    }

    public static void A02(C0NH c0nh, AOX aox, String str) {
        c0nh.DBI(AbstractC36434HSp.A00(240), str);
        C41800Jnn c41800Jnn = (C41800Jnn) aox.A04;
        Integer num = C0RG.A01;
        new J04(AbstractC36434HSp.A00(244));
        c41800Jnn.A07(num);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x010f  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) throws NumberFormatException {
        boolean z;
        EnumC51121OkR enumC51121OkR;
        EnumC51000OiK enumC51000OiK;
        String message;
        C115425bp c115425bp;
        C6JZ c6jz;
        switch (this.f831$t) {
            case 0:
                CircularArtPickerView.A01((View) this.A04, (FbUserSession) this.A03, (CircularArtPickerView) this.A00, (CompositionInfo) this.A01, (EffectItem) this.A02, false);
                break;
            case 1:
            case 2:
            case 3:
            default:
                ((C41800Jnn) this.A04).A07(C0RG.A00);
                break;
            case 4:
                C24750yX.A0G(th, 0);
                C167327sI c167327sI = (C167327sI) this.A04;
                C62112rg c62112rgA0A = C18O.A0A(c167327sI.A0q, C18M.A00(610));
                if (c62112rgA0A.isSampled()) {
                    PlayerOrigin playerOriginB6J = c167327sI.B6J();
                    C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
                    c62112rgA0A.A7f("player_origin", playerOriginB6J.A00);
                    String str = playerOriginB6J.A01;
                    String str2 = StrictModeDI.empty;
                    if (str == null) {
                        str = StrictModeDI.empty;
                    }
                    c62112rgA0A.A7f("player_suborigin", str);
                    c62112rgA0A.A7f("player_type", c167327sI.B6N().value);
                    String strBNI = c167327sI.BNI();
                    long j = 0;
                    if (strBNI != null) {
                        try {
                            j = Long.parseLong(strBNI);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(j));
                    c62112rgA0A.A7f("reason", th.getMessage());
                    c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(((C53860QhX) this.A03).A00.errorCode));
                    if (c188798v6A0Y != null) {
                        str2 = c188798v6A0Y.A08;
                    }
                    String strA0X = AbstractC165647oU.A0X(c62112rgA0A, c167327sI, str2);
                    long j2 = 0;
                    if (strA0X != null) {
                        try {
                            j2 = Long.parseLong(strA0X);
                        } catch (NumberFormatException unused2) {
                        }
                    }
                    c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(j2));
                    c62112rgA0A.A5g("video_time_position", Double.valueOf(c167327sI.Ahp()));
                    c62112rgA0A.A7f("video_url", C167327sI.A0C(c167327sI));
                    c62112rgA0A.Beo();
                }
                C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                if (c115415bo != null && (c115425bp = c115415bo.gen) != null && c115425bp.enable_cdn_url_logging_in_fb_groot_player && (c6jz = c167327sI.A0B) != null) {
                    C53860QhX c53860QhX = (C53860QhX) this.A03;
                    Pie pie = Pie.CDN_URL_EXPIRED;
                    C9ZU c9zu = C9ZU.FAILED;
                    String strA0C = C167327sI.A0C(c167327sI);
                    C50914Ogu c50914Ogu = c6jz.A00;
                    if (c50914Ogu != null) {
                        C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, C50914Ogu.A02(c50914Ogu));
                        if (c50974OhuA00 != null) {
                            long jAhp = c50914Ogu.A0B.Ahp();
                            C51608OwE c51608OwE = new C51608OwE();
                            C50974Ohu.A02(c51608OwE, c50974OhuA00, A01(pie, c9zu, c51608OwE, c53860QhX, strA0C), C50914Ogu.A02(c50914Ogu), jAhp, c50914Ogu.A01, SystemClock.elapsedRealtime());
                        }
                    }
                }
                C52385PmR c52385PmR = c167327sI.A0I;
                if (c52385PmR == null || !c52385PmR.A00.isCancelled()) {
                    z = C18O.A1Y(c167327sI.A0L, true);
                }
                boolean z2 = c167327sI.A1V.get();
                boolean z3 = C18N.A1X(c167327sI.A13, 36312995016153320L) && (message = th.getMessage()) != null && AbstractC18130li.A0V(message, "Video is not available", false);
                Integer numValueOf = Integer.valueOf(c167327sI.A02);
                String message2 = th.getMessage();
                C53860QhX c53860QhX2 = (C53860QhX) this.A03;
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("urlRefreshCallback: GraphQL uri query[%d] failed(t=%s). %s", numValueOf, message2, c53860QhX2.A02);
                if (z3) {
                    enumC51121OkR = EnumC51121OkR.A0T;
                    enumC51000OiK = EnumC51000OiK.A0G;
                } else {
                    enumC51121OkR = c53860QhX2.A01;
                    enumC51000OiK = c53860QhX2.A00;
                }
                C53860QhX c53860QhX3 = new C53860QhX(enumC51000OiK, enumC51121OkR, strLocaleSafe, c53860QhX2.A03);
                if (!z && !z2) {
                    C167327sI.A0b(c167327sI, (QXJ) this.A02, c53860QhX3, (C6JQ) this.A00, (C6JP) this.A01);
                    if (z3) {
                        c167327sI.A0D = c53860QhX3;
                    }
                }
                C167327sI.A0c(c167327sI, c53860QhX3);
                c167327sI.A1y.set(z ? AnonymousClass892.A02 : AnonymousClass892.A03);
                c167327sI.A0I = null;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0390 A[PHI: r3 r4
      0x0390: PHI (r3v10 java.lang.String) = (r3v9 java.lang.String), (r3v13 java.lang.String) binds: [B:142:0x038e, B:129:0x0356] A[DONT_GENERATE, DONT_INLINE]
      0x0390: PHI (r4v11 X.I4p) = (r4v10 X.I4p), (r4v16 X.I4p) binds: [B:142:0x038e, B:129:0x0356] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        Object obj2;
        HT4 ht4A0J;
        C38022I4p c38022I4p;
        Object obj3;
        HT4 ht4;
        String strA0m;
        Object obj4;
        String strLocaleSafe;
        boolean zA1V;
        String strName;
        C115425bp c115425bp;
        C6JZ c6jz;
        switch (this.f831$t) {
            case 0:
                CircularArtPickerView.A01((View) this.A04, (FbUserSession) this.A03, (CircularArtPickerView) this.A00, (CompositionInfo) this.A01, (EffectItem) this.A02, Boolean.TRUE.equals(obj));
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, 1620562065, -1089199112)) != null && (c38022I4p = (C38022I4p) ht4A0J.A0L(947624312, C38022I4p.class, 2015130118)) != null) {
                    ((JX0) this.A00).A01((FbUserSession) this.A03, c38022I4p.A0m());
                    ((DialogStateData) this.A02).A03(c38022I4p);
                    ((C41800Jnn) this.A04).A02();
                    break;
                } else {
                    A02(A00(this), this, "RapidReporting GraphQL call to fetch RapidReportingPrompt returned successfully but returned no RapidReportingPrompt");
                    break;
                }
                break;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (obj3 = abstractC1519679d2.A03) != null && (ht4 = (HT4) ((HT4) obj3).A0T(C58462jc.class, -1963895472)) != null && (c38022I4p = (C38022I4p) ht4.A0L(947624312, C38022I4p.class, -1341192667)) != null) {
                    strA0m = c38022I4p.A0m();
                    if (strA0m != null) {
                        ((JX0) this.A00).A01((FbUserSession) this.A03, strA0m);
                    }
                    ((DialogStateData) this.A02).A03(c38022I4p);
                    ((C41800Jnn) this.A04).A02();
                    break;
                } else {
                    A02(A00(this), this, "RapidReporting GraphQL call to fetch RapidReportingPrompt returned successfully but returned no RapidReportingPrompt");
                    break;
                }
                break;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 != null && (obj4 = abstractC1519679d3.A03) != null) {
                    HT4 ht42 = (HT4) obj4;
                    if (ht42.A0L(215867483, C31544EoV.class, 1244439288) != null) {
                        c38022I4p = (C38022I4p) AbstractC165607oQ.A0H(C18N.A0J(ht42, C31544EoV.class, 215867483, 1244439288), C38022I4p.class, 607352102, 2015130118);
                        strA0m = c38022I4p.A0m();
                        if (strA0m != null) {
                        }
                        ((DialogStateData) this.A02).A03(c38022I4p);
                        ((C41800Jnn) this.A04).A02();
                        break;
                    }
                }
                A02(A00(this), this, "EncryptedRapidReporting GraphQL call to fetch RapidReportingPrompt returned successfully but returned no RapidReportingPrompt");
                break;
            default:
                C200639fN c200639fN = (C200639fN) obj;
                C167327sI c167327sI = (C167327sI) this.A04;
                String strBNI = c167327sI.BNI();
                boolean z = false;
                if (c200639fN != null && strBNI != null && strBNI.equals(c200639fN.A03)) {
                    String str = c200639fN.A02;
                    if (str != null) {
                        boolean z2 = str.length() == 0;
                        Boolean boolValueOf = Boolean.valueOf(!z2);
                        Boolean boolValueOf2 = Boolean.valueOf(c200639fN.A05);
                        Boolean boolValueOf3 = Boolean.valueOf(c200639fN.A04);
                        C6J2 c6j2 = c200639fN.A01;
                        String str2 = StrictModeDI.empty;
                        if (c6j2 == null || (strName = c6j2.name()) == null) {
                            strName = StrictModeDI.empty;
                        }
                        boolean z3 = c200639fN.A06;
                        Boolean boolValueOf4 = Boolean.valueOf(z3);
                        Uri uri = c200639fN.A00;
                        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("hasAbrManifest: %b; isLiveStreaming: %b; isBroadcast: %b; broadcastStatus: %s, wasLiveVodReady: %b; new refreshed uri: %s", boolValueOf, boolValueOf2, boolValueOf3, strName, boolValueOf4, uri.toString());
                        String strA0C = C167327sI.A0C(c167327sI);
                        C6JP c6jp = (C6JP) this.A01;
                        C6JQ c6jq = (C6JQ) this.A00;
                        QXJ qxj = (QXJ) this.A02;
                        C53860QhX c53860QhX = (C53860QhX) this.A03;
                        VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
                        C6J1 c6j1 = null;
                        if (videoPlayerParamsBNR != null) {
                            c6j1 = new C6J1();
                            c6j1.A00(videoPlayerParamsBNR);
                        }
                        String str3 = c53860QhX.A02;
                        C24750yX.A0B(str3);
                        boolean z4 = false;
                        if (AbstractC18130li.A0V(str3, "Playback stuck buffering", false)) {
                            C115585c8 c115585c8 = c167327sI.A05;
                            if (c115585c8.A02() > 0) {
                                if (c6j1 != null) {
                                    c6j1.A0I = c115585c8.A02();
                                    c6j1.A1s = true;
                                }
                            } else if (c6j1 != null) {
                                c6j1.A1s = true;
                            }
                        }
                        if (AbstractC18130li.A0V(str3, AbstractC93724aA.A00(599), false) && AbstractC18130li.A0V(str3, "video/av01", false) && C18N.A1X(c167327sI.A13, 36314292092739913L) && c6j1 != null) {
                            c6j1.A2D = true;
                        }
                        if (AbstractC18130li.A0V(str3, AbstractC93724aA.A00(262), false) && C18N.A1X(c167327sI.A13, 36314292090446128L) && c6j1 != null) {
                            c6j1.A1v = true;
                        }
                        String strA0k = C18O.A0k(c167327sI.A13, 36877242042549031L);
                        if (strA0k.length() > 0 && AbstractC18130li.A0V(strA0k, String.valueOf(c53860QhX.A00.errorCode), false) && c6j1 != null) {
                            c6j1.A1t = true;
                        }
                        C24750yX.A0F(str3);
                        AbstractC18130li.A0V(str3, AbstractC93724aA.A00(1225), false);
                        if (c6j1 == null || c6j1.A0Z == null) {
                            C167327sI.A0b(c167327sI, qxj, new C53860QhX(EnumC51000OiK.A0B, EnumC51121OkR.A0T, "Cannot find original video data source"), c6jq, c6jp);
                        } else {
                            C188978vO c188978vO = c167327sI.A16;
                            String strA16 = AbstractC165627oS.A16(c167327sI);
                            String strA17 = AbstractC165627oS.A17(c167327sI.A1z);
                            String strA172 = c167327sI.A17();
                            String strValueOf = String.valueOf(c167327sI.BNI());
                            if (AbstractC131976Ja.A00()) {
                                C188978vO.A00(c188978vO, "fbgroot_reloadOnError", strA16, strA17, strA172).annotate(TraceFieldType.VideoId, strValueOf).report();
                            }
                            C45V c45vA00 = C4NU.A00(c6j1.A0Z);
                            c45vA00.A03 = uri;
                            if (str != null) {
                                c45vA00.A07 = str;
                            }
                            c6j1.A0Z = new VideoDataSource(c45vA00);
                            if (c167327sI.A1T() && z3) {
                                z4 = true;
                            }
                            c167327sI.A0b = z4;
                            C6J8 c6j8 = new C6J8(AbstractC93754aD.A0M(c167327sI.A0o));
                            c6j8.A02 = new VideoPlayerParams(c6j1);
                            C6J9 c6j9A01 = c6j8.A01();
                            if (c167327sI.A04 == null) {
                                c167327sI.A1Q.A05("FbGrootPlayer_Null_Container_After_Error", "FbGrootPlayer has null video container on reloadAfterError", c167327sI.BNI());
                            }
                            int iAhp = c167327sI.Ahp();
                            C1CI c1ci = c167327sI.A0s;
                            if (c1ci.A0A()) {
                                C167327sI.A0J(c167327sI.A04, c167327sI, c6j9A01, ((C105724xx) c167327sI.A0x.get()).A00);
                                c167327sI.Cub(EnumC105054wK.A24, iAhp);
                                if (c167327sI.A1U.get()) {
                                    c167327sI.ChJ(EnumC105054wK.A28);
                                }
                                c167327sI.A1y.set(AnonymousClass892.A05);
                            } else {
                                c1ci.A04(new AUU(c167327sI, c6j9A01, iAhp));
                            }
                            EnumC105054wK enumC105054wK = EnumC105054wK.A04;
                            C167327sI.A0U(c167327sI);
                            z4 = true;
                        }
                        C62112rg c62112rgA0A = C18O.A0A(c167327sI.A0q, C18M.A00(611));
                        if (c62112rgA0A.isSampled()) {
                            PlayerOrigin playerOriginB6J = c167327sI.B6J();
                            C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
                            c62112rgA0A.A7f("new_video_url", uri.toString());
                            c62112rgA0A.A7f("old_video_url", strA0C);
                            c62112rgA0A.A7f("player_origin", playerOriginB6J.A00);
                            String str4 = playerOriginB6J.A01;
                            if (str4 == null) {
                                str4 = StrictModeDI.empty;
                            }
                            c62112rgA0A.A7f("player_suborigin", str4);
                            c62112rgA0A.A7f("player_type", c167327sI.B6N().value);
                            c62112rgA0A.A7f("reason", strLocaleSafe);
                            c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(c53860QhX.A00.errorCode));
                            if (c188798v6A0Y != null) {
                                str2 = c188798v6A0Y.A08;
                            }
                            String strA0X = AbstractC165647oU.A0X(c62112rgA0A, c167327sI, str2);
                            long j = 0;
                            if (strA0X != null) {
                                try {
                                    j = Long.parseLong(strA0X);
                                } catch (NumberFormatException unused) {
                                }
                            }
                            c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(j));
                            c62112rgA0A.A5g("video_time_position", Double.valueOf(c167327sI.Ahp()));
                            c62112rgA0A.Beo();
                        }
                        C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                        if (c115415bo != null && (c115425bp = c115415bo.gen) != null && c115425bp.enable_cdn_url_logging_in_fb_groot_player && (c6jz = c167327sI.A0B) != null) {
                            Pie pie = Pie.CDN_URL_EXPIRED;
                            C9ZU c9zu = C9ZU.SUCCEEDED;
                            String string = uri.toString();
                            C50914Ogu c50914Ogu = c6jz.A00;
                            if (c50914Ogu != null) {
                                C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, C50914Ogu.A02(c50914Ogu));
                                if (c50974OhuA00 != null) {
                                    long jAhp = c50914Ogu.A0B.Ahp();
                                    C51608OwE c51608OwE = new C51608OwE();
                                    String strA01 = A01(pie, c9zu, c51608OwE, c53860QhX, strA0C);
                                    if (string != null) {
                                        c51608OwE.A07("cdn_new_media_url", string);
                                    }
                                    C50974Ohu.A02(c51608OwE, c50974OhuA00, strA01, C50914Ogu.A02(c50914Ogu), jAhp, c50914Ogu.A01, SystemClock.elapsedRealtime());
                                }
                            }
                        }
                        z = z4;
                        if (!z4) {
                        }
                    }
                    c167327sI.A1y.set(!z ? AnonymousClass892.A07 : AnonymousClass892.A03);
                    c167327sI.A0I = null;
                    break;
                } else {
                    strLocaleSafe = null;
                }
                C6JP c6jp2 = (C6JP) this.A01;
                C6JQ c6jq2 = (C6JQ) this.A00;
                QXJ qxj2 = (QXJ) this.A02;
                C53860QhX c53860QhX2 = (C53860QhX) this.A03;
                C167327sI.A0b(c167327sI, qxj2, new C53860QhX(c53860QhX2.A00, c53860QhX2.A01, StringFormatUtil.formatStrLocaleSafe("urlRefreshCallback: reloadAfterError failed, %s, %s", c53860QhX2.A02, strLocaleSafe), c53860QhX2.A03), c6jq2, c6jp2);
                C115585c8 c115585c82 = c167327sI.A05;
                if (c115585c82.A2P) {
                    zA1V = c115585c82.A2O;
                } else {
                    zA1V = C18N.A1V(C1DO.A09, c115585c82.A4q, 36312995029129509L);
                    c115585c82.A2O = zA1V;
                    c115585c82.A2P = true;
                }
                if (!zA1V) {
                    C167327sI.A0c(c167327sI, c53860QhX2);
                }
                c167327sI.A1y.set(!z ? AnonymousClass892.A07 : AnonymousClass892.A03);
                c167327sI.A0I = null;
                break;
        }
    }
}
