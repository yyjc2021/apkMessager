package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import com.google.common.base.Present;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.OjK, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51057OjK implements InterfaceC56019RuP {
    public WeakReference A00;
    public final /* synthetic */ C51056OjJ A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C51057OjK(C51056OjJ c51056OjJ) {
        this();
        this.A01 = c51056OjJ;
    }

    public static InterfaceC56019RuP A00(C51057OjK c51057OjK) {
        return (InterfaceC56019RuP) c51057OjK.A00.get();
    }

    private final String A01(String str, String str2) throws NumberFormatException {
        C51056OjJ c51056OjJ;
        AbstractC51089Ojq abstractC51089Ojq;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || (abstractC51089Ojq = (c51056OjJ = this.A01).A0C) == null) {
            return "";
        }
        int iA03 = abstractC51089Ojq.A03();
        AbstractC51089Ojq abstractC51089Ojq2 = c51056OjJ.A0C;
        if (abstractC51089Ojq2 != null) {
            float fA01 = MosScoreCalculation.A01(str, iA03, abstractC51089Ojq2.A02());
            if (fA01 == -1.0f) {
                return "";
            }
            Float fValueOf = Float.valueOf(fA01);
            AbstractC51089Ojq abstractC51089Ojq3 = c51056OjJ.A0C;
            if (abstractC51089Ojq3 != null) {
                Integer numValueOf = Integer.valueOf(abstractC51089Ojq3.A03());
                AbstractC51089Ojq abstractC51089Ojq4 = c51056OjJ.A0C;
                if (abstractC51089Ojq4 != null) {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.1f, confidence=%s, surface W=%d, H=%d", fValueOf, str2, numValueOf, Integer.valueOf(abstractC51089Ojq4.A02()));
                    C24750yX.A0C(strLocaleSafe);
                    return strLocaleSafe;
                }
            }
        }
        C24750yX.A0O("videoSurfaceTarget");
        throw C0RU.createAndThrow();
    }

    public final String A02() {
        VideoDataSource videoDataSource;
        Uri uri;
        VideoPlayerParams videoPlayerParamsAi8 = this.A01.A09.Ai8();
        return (videoPlayerParamsAi8 == null || (videoDataSource = videoPlayerParamsAi8.A0a) == null || (uri = videoDataSource.A07) == null) ? "" : String.valueOf(uri);
    }

    public final void A03(Uri uri, FbUserSession fbUserSession, EnumC105054wK enumC105054wK, String str, String str2) {
        C6J1 c6j1;
        EnumC105054wK enumC105054wK2 = enumC105054wK;
        C51056OjJ c51056OjJ = this.A01;
        VideoPlayerParams videoPlayerParamsAi8 = c51056OjJ.A09.Ai8();
        if (videoPlayerParamsAi8 != null) {
            c6j1 = new C6J1();
            c6j1.A00(videoPlayerParamsAi8);
        } else {
            c6j1 = new C6J1();
        }
        VideoDataSource videoDataSource = c6j1.A0Z;
        if (videoDataSource == null) {
            String str3 = c51056OjJ.A0K;
            if (str3 == null) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
            String strA00 = AbstractC165597oP.A00(299);
            if (fbUserSession != null) {
                C115545c3 c115545c3 = c51056OjJ.A0A;
                C6I3 c6i3 = C6I3.A09;
                InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
                PlayerOrigin playerOriginB6J = interfaceC56173RxD.B6J();
                if (playerOriginB6J == null) {
                    playerOriginB6J = PlayerOrigin.A0m;
                }
                String str4 = str3;
                c115545c3.A0b(fbUserSession, c6i3, playerOriginB6J, null, interfaceC56173RxD.Ai8(), null, null, new Present(EnumC51121OkR.A0T), new Present(EnumC51000OiK.A0B), null, strA00, str4, null, null, interfaceC56173RxD.AZF(), "", String.valueOf(interfaceC56173RxD.B6H()), null, "", "", "", "", 0, 0, 0, 0L, -1L, false, false, false, false);
            }
            c51056OjJ.A0J.A04(EnumC51000OiK.A0B, EnumC51121OkR.A0T, "PlaybackControllerImpl", str3, strA00);
            return;
        }
        C45V c45vA00 = C4NU.A00(videoDataSource);
        c45vA00.A03 = uri;
        if (str != null) {
            c45vA00.A07 = str;
        }
        c6j1.A0Z = new VideoDataSource(c45vA00);
        if (fbUserSession != null) {
            C51056OjJ.A03(fbUserSession, new VideoPlayerParams(c6j1), c51056OjJ, c51056OjJ.A0N, false, false);
        }
        float f = c51056OjJ.A00;
        if (f > 0.0f) {
            c51056OjJ.A0F(EnumC105054wK.A24, f);
        }
        InterfaceC56173RxD interfaceC56173RxD2 = c51056OjJ.A09;
        if (enumC105054wK == null) {
            enumC105054wK2 = EnumC105054wK.A28;
        }
        interfaceC56173RxD2.ChJ(enumC105054wK2);
        C51056OjJ.A08(c51056OjJ);
        C6IC c6ic = c51056OjJ.A0H;
        if (c6ic != null) {
            AbstractC50864Ofz.A1O(c6ic, "Color", str2);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void BoZ(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        C51056OjJ c51056OjJ = this.A01;
        C6IC c6ic = c51056OjJ.A0H;
        if (c6ic != null) {
            C24750yX.A0G(c51056OjJ.A0G, 1);
            c6ic.A0A(new C51835P5o());
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.BoZ(enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bok(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 0);
        C02M.A05("PlaybackControllerImpl.PlayerListener.onAfterVideoPaused", 354875950);
        try {
            C51056OjJ c51056OjJ = this.A01;
            int currentPosition = c51056OjJ.A09.getCurrentPosition();
            c51056OjJ.A0p.set(null);
            c51056OjJ.A0o.set(null);
            if (c51056OjJ.A0P) {
                C51056OjJ.A09(c51056OjJ, currentPosition);
            }
            if (c51056OjJ.A0G != C6IX.A0A) {
                C51056OjJ.A04(enumC105054wK, c51056OjJ, C6IX.A06);
            }
            HandlerC51060OjN handlerC51060OjN = c51056OjJ.A0E;
            HandlerC51060OjN.A00(handlerC51060OjN);
            handlerC51060OjN.removeMessages(2);
            handlerC51060OjN.A08 = C0RG.A0C;
            c51056OjJ.A0W.Chn(new RunnableC51124OkU(c51056OjJ));
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Bok(enumC105054wK, currentPosition);
            }
            C02M.A00(1765001630);
        } catch (Throwable th) {
            C02M.A00(-1196791915);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6 A[Catch: all -> 0x0177, TryCatch #0 {all -> 0x0177, blocks: (B:13:0x0042, B:15:0x0046, B:18:0x0050, B:20:0x0054, B:23:0x006d, B:24:0x007c, B:26:0x0080, B:27:0x008d, B:29:0x0091, B:30:0x009c, B:32:0x00a0, B:33:0x00a9, B:35:0x00ad, B:40:0x00b8, B:41:0x00bb, B:48:0x00d2, B:50:0x00d6, B:51:0x00df, B:52:0x00e2, B:54:0x00e6, B:55:0x00eb, B:57:0x00ef, B:45:0x00c8, B:47:0x00cc, B:58:0x00f7, B:60:0x00ff, B:62:0x0103, B:64:0x0107, B:66:0x0114, B:68:0x0124, B:70:0x0138, B:77:0x015c, B:78:0x0163, B:71:0x0148, B:75:0x0150, B:76:0x0158), top: B:110:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef A[Catch: all -> 0x0177, TryCatch #0 {all -> 0x0177, blocks: (B:13:0x0042, B:15:0x0046, B:18:0x0050, B:20:0x0054, B:23:0x006d, B:24:0x007c, B:26:0x0080, B:27:0x008d, B:29:0x0091, B:30:0x009c, B:32:0x00a0, B:33:0x00a9, B:35:0x00ad, B:40:0x00b8, B:41:0x00bb, B:48:0x00d2, B:50:0x00d6, B:51:0x00df, B:52:0x00e2, B:54:0x00e6, B:55:0x00eb, B:57:0x00ef, B:45:0x00c8, B:47:0x00cc, B:58:0x00f7, B:60:0x00ff, B:62:0x0103, B:64:0x0107, B:66:0x0114, B:68:0x0124, B:70:0x0138, B:77:0x015c, B:78:0x0163, B:71:0x0148, B:75:0x0150, B:76:0x0158), top: B:110:0x0042 }] */
    @Override // p000X.InterfaceC56019RuP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bol(EnumC105054wK enumC105054wK, long j) {
        int i;
        Object obj;
        AbstractC51089Ojq abstractC51089Ojq;
        C6IC c6ic;
        C197789Va c197789Va;
        C6IC c6ic2;
        C6IC c6ic3;
        C24750yX.A0G(enumC105054wK, 0);
        C02M.A05("PlaybackControllerImpl.PlayerListener.onAfterVideoPlayed", 1440748264);
        try {
            C51056OjJ c51056OjJ = this.A01;
            if (c51056OjJ.A0H != null) {
                boolean zA1W = C18O.A1W(c51056OjJ.A0G, C6IX.A03);
                C51056OjJ.A04(enumC105054wK, c51056OjJ, C6IX.A08);
                C02M.A05("PlaybackControllerImpl.post.onAfterVideoPlayed", 963165632);
                try {
                    C6IC c6ic4 = c51056OjJ.A0H;
                    if (c6ic4 != null) {
                        c6ic4.A0A(new C6IE(j));
                    }
                    C02M.A00(1257245543);
                    C02M.A05("PlaybackControllerImpl.updateVideoSpec", 1709498464);
                } catch (Throwable th) {
                    th = th;
                    i = 1406902894;
                }
                try {
                    if (c51056OjJ.A0q) {
                        InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
                        C188798v6 c188798v6B05 = interfaceC56173RxD.B05();
                        if (c188798v6B05 != null) {
                            C6IC c6ic5 = c51056OjJ.A0H;
                            if (c6ic5 != null) {
                                AbstractC50864Ofz.A1O(c6ic5, AbstractC36434HSp.A00(91), AbstractC93744aC.A0v("%s; %s=%s", Arrays.copyOf(new Object[]{interfaceC56173RxD.AZF(), AbstractC165597oP.A00(373), c188798v6B05.A0C ? "Yes" : "No"}, 3)));
                            }
                            C6IC c6ic6 = c51056OjJ.A0H;
                            if (c6ic6 != null) {
                                AbstractC50864Ofz.A1O(c6ic6, "Mime", C24750yX.A03(AnonymousClass001.A0k()));
                            }
                            C6IC c6ic7 = c51056OjJ.A0H;
                            if (c6ic7 != null) {
                                AbstractC50864Ofz.A1O(c6ic7, AbstractC36434HSp.A00(86), c188798v6B05.A08);
                            }
                            C6IC c6ic8 = c51056OjJ.A0H;
                            if (c6ic8 != null) {
                                AbstractC50864Ofz.A1O(c6ic8, AbstractC36434HSp.A00(85), "");
                            }
                            C6IC c6ic9 = c51056OjJ.A0H;
                            if (c6ic9 != null) {
                                String str = c188798v6B05.A03;
                                if (str == null) {
                                    str = "";
                                }
                                AbstractC50864Ofz.A1O(c6ic9, "Format", str);
                            }
                            EnumC51013OiX enumC51013OiX = c188798v6B05.A02;
                            boolean z = enumC51013OiX.isSpatial;
                            String strA00 = AbstractC165597oP.A00(286);
                            if (z) {
                                c6ic = c51056OjJ.A0H;
                                if (c6ic != null) {
                                    c197789Va = new C197789Va(strA00, enumC51013OiX.toString());
                                    c6ic.A0A(c197789Va);
                                }
                                c6ic2 = c51056OjJ.A0H;
                                if (c6ic2 != null) {
                                    AbstractC50864Ofz.A1O(c6ic2, "ABR", "");
                                }
                                c6ic3 = c51056OjJ.A0H;
                                if (c6ic3 != null) {
                                    AbstractC50864Ofz.A1O(c6ic3, "uumos_cs", c188798v6B05.A0A);
                                }
                            } else {
                                c6ic = c51056OjJ.A0H;
                                if (c6ic != null) {
                                    c197789Va = new C197789Va(strA00, "");
                                    c6ic.A0A(c197789Va);
                                }
                                c6ic2 = c51056OjJ.A0H;
                                if (c6ic2 != null) {
                                }
                                c6ic3 = c51056OjJ.A0H;
                                if (c6ic3 != null) {
                                }
                            }
                        }
                        if (c51056OjJ.A09.Bbb() && (abstractC51089Ojq = c51056OjJ.A0C) != null) {
                            C6IC c6ic10 = c51056OjJ.A0H;
                            if (c6ic10 != null) {
                                String strA002 = AbstractC165597oP.A00(396);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(abstractC51089Ojq.A06());
                                sbA0k.append('[');
                                AbstractC51089Ojq abstractC51089Ojq2 = c51056OjJ.A0C;
                                if (abstractC51089Ojq2 != null) {
                                    sbA0k.append(AbstractC18990nK.A00(abstractC51089Ojq2.A05()));
                                    sbA0k.append("]surface[");
                                    AbstractC51089Ojq abstractC51089Ojq3 = c51056OjJ.A0C;
                                    if (abstractC51089Ojq3 != null) {
                                        sbA0k.append(AbstractC18990nK.A00(abstractC51089Ojq3.A00));
                                        AbstractC50864Ofz.A1O(c6ic10, strA002, C18P.A0p(sbA0k));
                                    }
                                }
                                C24750yX.A0O("videoSurfaceTarget");
                                throw C0RU.createAndThrow();
                            }
                            C6IC c6ic11 = c51056OjJ.A0H;
                            if (c6ic11 != null) {
                                AbstractC50864Ofz.A1O(c6ic11, "mos", c188798v6B05 != null ? A01(c188798v6B05.A07, c188798v6B05.A04) : "");
                            }
                        }
                    }
                    C02M.A00(86851975);
                    AtomicReference atomicReference = c51056OjJ.A0p;
                    C82663sU c82663sU = (C82663sU) atomicReference.get();
                    if (c82663sU != null && zA1W && (obj = c82663sU.A01) != null) {
                        C24750yX.A0G((C6JV) obj, 1);
                        AbstractC93754aD.A0I(c51056OjJ.A0a).postDelayed(new KVJ(c51056OjJ, atomicReference), 0L);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 1996430296;
                    C02M.A00(i);
                    throw th;
                }
            }
            C51058OjL c51058OjL = c51056OjJ.A0D;
            if (!c51058OjL.A00) {
                C51056OjJ c51056OjJ2 = c51058OjL.A01;
                if (C18N.A1X(AbstractC165637oT.A0e(c51056OjJ2.A0Y), 2342154638425591315L)) {
                    c51058OjL.A00 = true;
                    C6IC c6ic12 = c51056OjJ2.A0H;
                    if (c6ic12 != null) {
                        c6ic12.A0A(new C6IK());
                    }
                }
            }
            HandlerC51060OjN handlerC51060OjN = c51056OjJ.A0E;
            handlerC51060OjN.A08 = C0RG.A00;
            handlerC51060OjN.A00 = handlerC51060OjN.A02.now();
            AbstractC50865Og0.A1L(handlerC51060OjN);
            C209639xz c209639xz = c51056OjJ.A0m;
            if (c209639xz != null) {
                c209639xz.A02(true, c51056OjJ.Ahp() - c51056OjJ.A09.Ava());
            }
            C51056OjJ.A09(c51056OjJ, -1);
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Bol(enumC105054wK, j);
            }
            C02M.A00(500021199);
        } catch (Throwable th3) {
            C02M.A00(937361768);
            throw th3;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Boz() {
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.Boz();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Brf(EnumC105054wK enumC105054wK) {
        C02M.A05("PlaybackControllerImpl.PlayerListener.onBeforeVideoPlay", 1914431890);
        try {
            C6IC c6ic = this.A01.A0H;
            if (c6ic != null) {
                c6ic.A0A(new C6IG());
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Brf(enumC105054wK);
            }
            C02M.A00(1940981951);
        } catch (Throwable th) {
            C02M.A00(1922656541);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bz2(List list) {
        C6IC c6ic;
        C02M.A05("PlaybackControllerImpl.PlayerListener.onCues", -980104070);
        try {
            C51056OjJ c51056OjJ = this.A01;
            if (c51056OjJ.A0G == C6IX.A08 && (c6ic = c51056OjJ.A0H) != null) {
                C138406dz c138406dz = new C138406dz();
                c138406dz.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c138406dz);
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Bz2(list);
            }
            C02M.A00(-493785584);
        } catch (Throwable th) {
            C02M.A00(924775513);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Bz9(List list) {
        C24750yX.A0G(list, 0);
        C02M.A05("PlaybackControllerImpl.PlayerListener.onCustomQualitiesUpdated", -1147379455);
        try {
            C6IC c6ic = this.A01.A0H;
            if (c6ic != null) {
                C51836P5p c51836P5p = new C51836P5p();
                c51836P5p.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c51836P5p);
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Bz9(list);
            }
            C02M.A00(154392443);
        } catch (Throwable th) {
            C02M.A00(775642851);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0179 A[Catch: all -> 0x019a, TryCatch #1 {all -> 0x019a, blocks: (B:3:0x0011, B:6:0x0030, B:8:0x0034, B:10:0x0038, B:12:0x003c, B:14:0x004d, B:16:0x0051, B:18:0x0059, B:20:0x005d, B:22:0x0073, B:23:0x007c, B:25:0x0083, B:26:0x0090, B:28:0x0095, B:30:0x009d, B:32:0x00a5, B:34:0x00b7, B:50:0x0188, B:51:0x018a, B:53:0x0190, B:36:0x00d6, B:38:0x00e0, B:39:0x00f4, B:41:0x0131, B:43:0x014b, B:45:0x0168, B:46:0x016e, B:44:0x0161, B:47:0x0179, B:49:0x017d), top: B:61:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017d A[Catch: all -> 0x019a, TryCatch #1 {all -> 0x019a, blocks: (B:3:0x0011, B:6:0x0030, B:8:0x0034, B:10:0x0038, B:12:0x003c, B:14:0x004d, B:16:0x0051, B:18:0x0059, B:20:0x005d, B:22:0x0073, B:23:0x007c, B:25:0x0083, B:26:0x0090, B:28:0x0095, B:30:0x009d, B:32:0x00a5, B:34:0x00b7, B:50:0x0188, B:51:0x018a, B:53:0x0190, B:36:0x00d6, B:38:0x00e0, B:39:0x00f4, B:41:0x0131, B:43:0x014b, B:45:0x0168, B:46:0x016e, B:44:0x0161, B:47:0x0179, B:49:0x017d), top: B:61:0x0011 }] */
    @Override // p000X.InterfaceC56019RuP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3U(EnumC52206Pfv enumC52206Pfv, String str, String str2) {
        C6IC c6ic;
        String strA00;
        VideoPlayerParams videoPlayerParamsAi8;
        long j;
        boolean zA0V = C24750yX.A0V(str, enumC52206Pfv);
        C02M.A05("PlaybackControllerImpl.PlayerListener.onError", -2042569478);
        try {
            C51056OjJ c51056OjJ = this.A01;
            boolean zA00 = c51056OjJ.A0G.A00();
            C51056OjJ.A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A04);
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c51056OjJ.A03);
            InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
            if (interfaceC56173RxD == null || !zA00) {
                c6ic = c51056OjJ.A0H;
                if (c6ic != null) {
                    c6ic.A0A(new C6IJ(enumC52206Pfv, EnumC51000OiK.A1Z, str, str2));
                }
            } else if (enumC52206Pfv == EnumC52206Pfv.A0D || enumC52206Pfv == EnumC52206Pfv.A0E) {
                VideoPlayerParams videoPlayerParamsAi82 = interfaceC56173RxD.Ai8();
                PlayerOrigin playerOriginB6J = c51056OjJ.B6J();
                C6I3 c6i3B6N = c51056OjJ.B6N();
                int iAWn = c51056OjJ.A09.AWn();
                String strA002 = c51056OjJ.A0B.A0C.A00(c51056OjJ.A0K);
                C115545c3 c115545c3 = c51056OjJ.A0A;
                c115545c3.A0l(c6i3B6N, enumC52206Pfv, playerOriginB6J, videoPlayerParamsAi82, strA002, str2, iAWn);
                if (str2.equals(AbstractC93724aA.A00(368))) {
                    strA00 = AbstractC165597oP.A00(362);
                } else {
                    String strA02 = A02();
                    String strA0Z = AbstractC10760Rg.A0Z("&replica=", str2);
                    String strReplaceFirst = strA02.replaceFirst(AbstractC165597oP.A00(241), strA0Z);
                    if (strReplaceFirst.contains(strA0Z)) {
                        A03(C0C4.A04(strReplaceFirst), fbUserSessionA0M, EnumC105054wK.A2H, null, "yellow");
                        c115545c3.A0o(c6i3B6N, playerOriginB6J, videoPlayerParamsAi82, strA002, strA02, str2, strReplaceFirst, iAWn);
                    } else {
                        strA00 = AbstractC165597oP.A00(365);
                    }
                }
                c115545c3.A0n(c6i3B6N, playerOriginB6J, videoPlayerParamsAi82, strA002, strA00, iAWn);
                c6ic = c51056OjJ.A0H;
                if (c6ic != null) {
                }
            } else if (enumC52206Pfv != EnumC52206Pfv.A0R || !C18N.A1X(AbstractC165637oT.A0e(c51056OjJ.A0Y), 36323938583991209L) || c51056OjJ.A0K == null || (videoPlayerParamsAi8 = c51056OjJ.A09.Ai8()) == null || videoPlayerParamsAi8.A1a) {
                InterfaceC56173RxD interfaceC56173RxD2 = c51056OjJ.A09;
                if (interfaceC56173RxD2.BNU() == C0RG.A00) {
                    interfaceC56173RxD2.D6U(EnumC105054wK.A2g, C0RG.A01, null);
                    c51056OjJ.A09.ChJ(EnumC105054wK.A28);
                    C51056OjJ.A08(c51056OjJ);
                }
            } else {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c51056OjJ.A0b), C18M.A00(609));
                if (c62112rgA0A.isSampled()) {
                    PlayerOrigin playerOriginB6J2 = c51056OjJ.B6J();
                    String str3 = c51056OjJ.A0K;
                    AbstractC44810L6p.A1J(str3);
                    try {
                        j = Long.parseLong(str3);
                    } catch (NumberFormatException unused) {
                        j = 0;
                    }
                    AbstractC50864Ofz.A1M(c62112rgA0A, j);
                    C51056OjJ.A02(c62112rgA0A, playerOriginB6J2, c51056OjJ, "video_url", A02());
                }
                int i = c51056OjJ.A02;
                if (i < 3) {
                    c51056OjJ.A02 = i + 1;
                    C52385PmR c52385PmR = c51056OjJ.A0I;
                    if (c52385PmR != null && c52385PmR.A00.isDone()) {
                        C188968vN c188968vN = (C188968vN) C273418w.A0D(c51056OjJ.A0h);
                        C24750yX.A0G(fbUserSessionA0M, zA0V ? 1 : 0);
                        C24750yX.A0G(c188968vN, 2);
                        String str4 = c51056OjJ.A0K;
                        if (str4 != null) {
                            C85303yD c85303yDA01 = c188968vN.A01(fbUserSessionA0M, C188968vN.A00(str4), new AOI(str4, new REF(zA0V ? 1 : 0, fbUserSessionA0M, this, c51056OjJ), 4), zA0V);
                            C52385PmR c52385PmR2 = new C52385PmR();
                            c52385PmR2.A00 = c85303yDA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c51056OjJ.A0I = c52385PmR2;
                        }
                    }
                }
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.C3U(enumC52206Pfv, str, str2);
            }
            C02M.A00(1157509969);
        } catch (Throwable th) {
            C02M.A00(1399164808);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CJV(Bitmap bitmap) {
        C1BN.A0A();
        C51056OjJ c51056OjJ = this.A01;
        String str = c51056OjJ.A0K;
        if (str != null) {
            QG5 qg5 = (QG5) C273418w.A0D(c51056OjJ.A0c);
            qg5.A00.A05(str, new QHo(bitmap, qg5));
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CJV(bitmap);
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CVp() {
        C02M.A05("PlaybackControllerImpl.PlayerListener.onStartBuffering", 1349879944);
        try {
            C51056OjJ c51056OjJ = this.A01;
            if (c51056OjJ.A0G == C6IX.A08) {
                C51056OjJ.A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A03);
            }
            C209639xz c209639xz = c51056OjJ.A0m;
            if (c209639xz != null) {
                c209639xz.A01(false, c51056OjJ.Ahp());
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.CVp();
            }
            C02M.A00(292649571);
        } catch (Throwable th) {
            C02M.A00(-941690594);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CWx() {
        C02M.A05("PlaybackControllerImpl.PlayerListener.onStopBuffering", 948306681);
        try {
            C51056OjJ c51056OjJ = this.A01;
            if (c51056OjJ.A0G == C6IX.A03) {
                C51056OjJ.A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A08);
            }
            C209639xz c209639xz = c51056OjJ.A0m;
            if (c209639xz != null) {
                c209639xz.A02(false, c51056OjJ.Ahp() - c51056OjJ.A09.Ava());
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.CWx();
            }
            C02M.A00(2091724001);
        } catch (Throwable th) {
            C02M.A00(1357338426);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CXH(int i) {
        C02M.A05("PlaybackControllerImpl.PlayerListener.onStreamComplete", -1094516330);
        try {
            C51056OjJ c51056OjJ = this.A01;
            if (c51056OjJ.A0H != null) {
                C51056OjJ.A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A07);
                C6IC c6ic = c51056OjJ.A0H;
                if (c6ic != null) {
                    C6IQ c6iq = new C6IQ();
                    c6iq.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6ic.A0A(c6iq);
                }
            }
            c51056OjJ.A0p.set(null);
            c51056OjJ.A0o.set(null);
            c51056OjJ.A0D.A00 = false;
            HandlerC51060OjN handlerC51060OjN = c51056OjJ.A0E;
            HandlerC51060OjN.A00(handlerC51060OjN);
            handlerC51060OjN.removeMessages(2);
            handlerC51060OjN.A08 = C0RG.A0C;
            String str = c51056OjJ.A0K;
            if (str != null) {
                ((C189188vj) C273418w.A0D(c51056OjJ.A0f)).A00.A05(str, 0);
            }
            c51056OjJ.A0W.Chn(new RunnableC51124OkU(c51056OjJ));
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.CXH(i);
            }
            C02M.A00(200174380);
        } catch (Throwable th) {
            C02M.A00(-1544235635);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CXO(String str, String str2, String str3, String str4) {
        C6IC c6ic;
        C24750yX.A0G(str, 0);
        C02M.A05("PlaybackControllerImpl.PlayerListener.onStreamFormatDescriptionChanged", 1244927702);
        try {
            C51056OjJ c51056OjJ = this.A01;
            C6IC c6ic2 = c51056OjJ.A0H;
            if (c6ic2 != null && c51056OjJ.A0q) {
                AbstractC50864Ofz.A1O(c6ic2, "Format", str);
                if (c51056OjJ.A09.Bbb() && (c6ic = c51056OjJ.A0H) != null) {
                    AbstractC50864Ofz.A1O(c6ic, "mos", A01(str2, str3));
                }
                C6IC c6ic3 = c51056OjJ.A0H;
                if (c6ic3 != null) {
                    c6ic3.A0A(new C51834P5n());
                }
            }
            WeakReference weakReference = this.A00;
            if (weakReference.get() != null) {
                Object obj = weakReference.get();
                C24750yX.A0F(obj);
                ((InterfaceC56019RuP) obj).CXO(str, str2, str3, str4);
            }
            C02M.A00(-1786439957);
        } catch (Throwable th) {
            C02M.A00(265490340);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYW() {
        C6IC c6ic = this.A01.A0H;
        if (c6ic != null) {
            c6ic.A0A(new C51837P5q());
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYW();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYh() {
        C6IC c6ic = this.A01.A0H;
        if (c6ic != null) {
            c6ic.A0A(new C9VZ());
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYh();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void CYs() {
        C6IC c6ic = this.A01.A0H;
        if (c6ic != null) {
            c6ic.A0A(new C51838P5r());
        }
        InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
        if (interfaceC56019RuPA00 != null) {
            interfaceC56019RuPA00.CYs();
        }
    }

    @Override // p000X.InterfaceC56019RuP
    public void Cdt(int i, int i2) {
        C02M.A05("PlaybackControllerImpl.PlayerListener.onVideoSizeUpdated", 1025314946);
        try {
            C6IC c6ic = this.A01.A0H;
            if (c6ic != null) {
                c6ic.A0A(new C131946Ix(i, i2));
            }
            InterfaceC56019RuP interfaceC56019RuPA00 = A00(this);
            if (interfaceC56019RuPA00 != null) {
                interfaceC56019RuPA00.Cdt(i, i2);
            }
            C02M.A00(-509098623);
        } catch (Throwable th) {
            C02M.A00(359624208);
            throw th;
        }
    }

    public C51057OjK() {
        this.A00 = AbstractC93734aB.A1C(null);
    }
}
