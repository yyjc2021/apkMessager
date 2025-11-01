package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;

/* renamed from: X.6fC */
/* loaded from: classes4.dex */
public final class C139016fC {
    public InterfaceC55960RtG A00;
    public final C0M4 A02;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C1Ae A08;
    public final C273418w A03 = C273518x.A00(16424);
    public final C273418w A09 = C273518x.A00(148433);
    public final C273418w A04 = C273518x.A00(49287);
    public final Object A0A = new Object();
    public final C273418w A05 = C273518x.A00(131091);
    public final Queue A0B = new LinkedList();
    public volatile Integer A0C = C0RG.A01;
    public Integer A01 = C0RG.A00;

    public C139016fC(C1Ae c1Ae) {
        this.A08 = c1Ae;
        int i = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36317410237886973L) ? 16958 : 16442;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A06 = C273318u.A03(interfaceC76673fl, i);
        this.A07 = C273318u.A03(interfaceC76673fl, 16405);
        this.A02 = C273318u.A03(interfaceC76673fl, 148420);
    }

    private final C50899Ogd A00() {
        return (C50899Ogd) this.A09.A00.get();
    }

    private final void A01() {
        A00().A05("vmrecording_duration", String.valueOf(((C50900Oge) this.A02.get()).A04 / 1000));
        A00().A02("vmrecording_fail");
        QuickPerformanceLogger quickPerformanceLogger = A00().A01.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(299643486, (short) 2);
        }
        QH0.A02++;
    }

    private final void A02() {
        A00().A05("vmrecording_duration", String.valueOf(((C50900Oge) this.A02.get()).A04 / 1000));
        A00().A02("vmrecording_success");
        QuickPerformanceLogger quickPerformanceLogger = A00().A01.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(299643486, (short) 2);
        }
        QH0.A02++;
    }

    public static final void A03(FbUserSession fbUserSession, SUP sup, C139016fC c139016fC) {
        Executor executor;
        Runnable runnableC56279RzX;
        synchronized (c139016fC.A0A) {
            c139016fC.A0B.add(sup);
            if (C18N.A1X(AbstractC93744aC.A0L(c139016fC.A05), 36317410238149118L)) {
                executor = (AnonymousClass469) c139016fC.A07.get();
                runnableC56279RzX = new RunnableC59676TvH(fbUserSession, c139016fC);
            } else {
                executor = (C48J) c139016fC.A06.get();
                runnableC56279RzX = new RunnableC56279RzX(fbUserSession, c139016fC);
            }
            executor.execute(runnableC56279RzX);
        }
    }

    public static final void A04(FbUserSession fbUserSession, C139016fC c139016fC) throws IOException {
        Object objPoll;
        Object objA0P;
        Integer num;
        Object obj;
        C1CI c1ciA07;
        RunnableC50898Ogc runnableC50898Ogc;
        Integer num2;
        C50899Ogd c50899OgdA00;
        String str;
        MediaResource mediaResource;
        while (true) {
            synchronized (c139016fC.A0A) {
                Queue queue = c139016fC.A0B;
                if (queue.isEmpty()) {
                    return;
                }
                objPoll = queue.poll();
                if (objPoll == null) {
                    throw AnonymousClass001.A0P("At this moment, current action should not be null");
                }
            }
            SUP sup = (SUP) objPoll;
            if (sup != null) {
                switch (sup.ordinal()) {
                    case 0:
                        c139016fC.A00().A03("start_recording_internal");
                        c139016fC.A00().A02("vmrecording_start");
                        if (c139016fC.A0C == C0RG.A01) {
                            C0M4 c0m4 = c139016fC.A02;
                            C50900Oge c50900Oge = (C50900Oge) c0m4.get();
                            Integer num3 = c139016fC.A01;
                            C24750yX.A0G(num3, 1);
                            objA0P = null;
                            c50900Oge.A0J = null;
                            c50900Oge.A0K = null;
                            c50900Oge.A05 = C273418w.A00(c50900Oge.A0A);
                            c50900Oge.A04 = 0L;
                            c50900Oge.A0L = num3;
                            num = C0RG.A00;
                            boolean zA05 = C50900Oge.A05(fbUserSession, c50900Oge, num);
                            C50899Ogd c50899OgdA002 = c139016fC.A00();
                            if (zA05) {
                                c50899OgdA002.A02("start_ok");
                                c139016fC.A0C = num;
                                c1ciA07 = C273418w.A07(c139016fC.A03);
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num, objA0P);
                                c1ciA07.A04(runnableC50898Ogc);
                                break;
                            } else {
                                c50899OgdA002.A02("start_error");
                                c139016fC.A01();
                                obj = c0m4.get();
                                objA0P = ((C50900Oge) obj).A0M;
                                num = C0RG.A0j;
                                c1ciA07 = C273418w.A07(c139016fC.A03);
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num, objA0P);
                                c1ciA07.A04(runnableC50898Ogc);
                            }
                        } else {
                            c139016fC.A00().A02("audio_recorder_notopen1");
                            c139016fC.A01();
                            objA0P = AnonymousClass001.A0P("Requested starting recording when audio recorder wasn't open.");
                            num = C0RG.A0j;
                            c1ciA07 = C273418w.A07(c139016fC.A03);
                            runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num, objA0P);
                            c1ciA07.A04(runnableC50898Ogc);
                        }
                    case 1:
                        c139016fC.A00().A03("resume_recording_internal");
                        c139016fC.A00().A02("vmrecording_start");
                        Integer num4 = c139016fC.A0C;
                        num2 = C0RG.A01;
                        if (num4 != num2) {
                            c50899OgdA00 = c139016fC.A00();
                            str = "audio_recorder_notopen2";
                            c50899OgdA00.A02(str);
                            c139016fC.A01();
                            break;
                        } else {
                            C0M4 c0m42 = c139016fC.A02;
                            C50900Oge c50900Oge2 = (C50900Oge) c0m42.get();
                            c50900Oge2.A05 = C273418w.A00(c50900Oge2.A0A);
                            boolean zA052 = C50900Oge.A05(fbUserSession, c50900Oge2, num2);
                            C50899Ogd c50899OgdA003 = c139016fC.A00();
                            if (zA052) {
                                c50899OgdA003.A02("resume_recording_ok");
                                c139016fC.A0C = C0RG.A00;
                                mediaResource = null;
                                c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                                c1ciA07.A04(runnableC50898Ogc);
                                break;
                            } else {
                                c50899OgdA003.A02("resume_error");
                                c139016fC.A01();
                                obj = c0m42.get();
                                objA0P = ((C50900Oge) obj).A0M;
                                num = C0RG.A0j;
                                c1ciA07 = C273418w.A07(c139016fC.A03);
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num, objA0P);
                                c1ciA07.A04(runnableC50898Ogc);
                            }
                        }
                    case 2:
                        if (c139016fC.A0C != C0RG.A00) {
                            c50899OgdA00 = c139016fC.A00();
                            str = "stop_recording_error";
                            c50899OgdA00.A02(str);
                            c139016fC.A01();
                            break;
                        } else {
                            ((C50900Oge) c139016fC.A02.get()).A06();
                            c139016fC.A00().A02("stop_recording_ok");
                            num2 = C0RG.A0C;
                            mediaResource = null;
                            c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                            runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                            c1ciA07.A04(runnableC50898Ogc);
                            break;
                        }
                    case 3:
                        if (c139016fC.A0C != C0RG.A00) {
                            c50899OgdA00 = c139016fC.A00();
                            str = "finish_recording_invalid_state";
                            c50899OgdA00.A02(str);
                            c139016fC.A01();
                            break;
                        } else {
                            C0M4 c0m43 = c139016fC.A02;
                            C50900Oge c50900Oge3 = (C50900Oge) c0m43.get();
                            Uri uriA01 = C50900Oge.A01(fbUserSession, c50900Oge3, c50900Oge3.A0N ? C0RG.A0C : C0RG.A01);
                            long j = ((C50900Oge) c0m43.get()).A04;
                            c139016fC.A0C = C0RG.A01;
                            C50899Ogd c50899OgdA004 = c139016fC.A00();
                            if (uriA01 != null) {
                                c50899OgdA004.A02("finish_recording_ok");
                                c139016fC.A02();
                                num2 = C0RG.A0N;
                                String string = uriA01.toString();
                                C24750yX.A0C(string);
                                String str2 = string.endsWith(".ogg") ? "audio/opus" : "audio/mpeg";
                                Comparator comparator = MediaResource.A1H;
                                C5VS c5vs = new C5VS();
                                c5vs.A0G = uriA01;
                                c5vs.A07(C5VO.A04);
                                c5vs.A0Z = new MediaResourceSendSource(C5VY.A0l, C5VZ.A02);
                                c5vs.A08 = j;
                                c5vs.A0x = str2;
                                ((C5VN) c139016fC.A04.A00.get()).A0C(fbUserSession, c5vs);
                                mediaResource = new MediaResource(c5vs);
                                c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                                c1ciA07.A04(runnableC50898Ogc);
                                break;
                            } else {
                                c50899OgdA004.A02("finish_recording_no_uri");
                                c139016fC.A01();
                                num2 = C0RG.A0N;
                                mediaResource = null;
                                c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                                runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                                c1ciA07.A04(runnableC50898Ogc);
                            }
                        }
                    case 4:
                        Integer num5 = c139016fC.A0C;
                        Integer num6 = C0RG.A00;
                        if (num5 == num6) {
                            C50900Oge c50900Oge4 = (C50900Oge) c139016fC.A02.get();
                            if (c50900Oge4.A0N) {
                                num6 = C0RG.A0N;
                            }
                            C50900Oge.A01(fbUserSession, c50900Oge4, num6);
                            c139016fC.A00().A02("cancel_recording_ok");
                            c139016fC.A02();
                            c139016fC.A0C = C0RG.A01;
                        } else {
                            c139016fC.A00().A02("cancel_recording_error");
                            c139016fC.A01();
                        }
                        num2 = C0RG.A0N;
                        mediaResource = null;
                        c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                        runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                        c1ciA07.A04(runnableC50898Ogc);
                        break;
                    case 5:
                        if (c139016fC.A0C != C0RG.A01) {
                            break;
                        } else {
                            num2 = C0RG.A0Y;
                            mediaResource = null;
                            c1ciA07 = (C1CI) c139016fC.A03.A00.get();
                            runnableC50898Ogc = new RunnableC50898Ogc(fbUserSession, c139016fC, num2, mediaResource);
                            c1ciA07.A04(runnableC50898Ogc);
                            break;
                        }
                }
            }
        }
    }

    public static final void A05(SUP sup, C139016fC c139016fC) {
        synchronized (c139016fC.A0A) {
            Iterator it = c139016fC.A0B.iterator();
            while (it.hasNext()) {
                if (((SUP) it.next()) == sup) {
                    it.remove();
                }
            }
        }
    }

    public final double A06() {
        C50900Oge c50900Oge = (C50900Oge) this.A02.get();
        try {
            InterfaceC55945Rsy interfaceC55945Rsy = c50900Oge.A0H;
            if (interfaceC55945Rsy == null || !c50900Oge.A0O) {
                return 0.0d;
            }
            int iAxy = interfaceC55945Rsy.Axy();
            double d = (iAxy * 0.4d) + (c50900Oge.A00 * 0.6d);
            c50900Oge.A00 = d;
            int i = c50900Oge.A02;
            if (iAxy <= i) {
                iAxy = i;
            }
            c50900Oge.A02 = iAxy;
            return d;
        } catch (Throwable th) {
            C18960nH.A06(C50900Oge.class, "Error occurred when querying the recorder amplitude.", th);
            return 0.0d;
        }
    }

    @NeverInline
    public final void A07(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A05(SUP.A06, this);
        A03(fbUserSession, SUP.A02, this);
    }

    @NeverInline
    public final void A08(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A05(SUP.A06, this);
        A05(SUP.A04, this);
        A03(fbUserSession, SUP.A03, this);
    }
}
