package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.particles.base.MessagingParticlesInterface;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.3U4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3U4 implements InterfaceC75983eJ {

    /* renamed from: $t */
    public final int f324$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C3U4(int i, Object obj, Object obj2, Object obj3) {
        this.f324$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bc  */
    @Override // p000X.InterfaceC75983eJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bwb(C60942pY c60942pY) {
        C0M4 c0m4;
        MessagingParticlesInterface messagingParticlesInterface;
        S3Y s3y;
        C0M4 c0m42;
        MessagingParticlesInterface messagingParticlesInterface2;
        S3Y s3y2;
        C60962pa c60962pa;
        C60932pX c60932pX;
        C60962pa c60962pa2;
        C69903Hz c69903Hz;
        C60942pY c60942pY2;
        String message;
        switch (this.f324$t) {
            case 0:
                C24750yX.A0G(c60942pY, 0);
                if (c60942pY.A09() && (c60962pa = (C60962pa) c60942pY.A04()) != null && c60962pa.A04) {
                    ((JRQ) this.A02).A00 = true;
                    ((C40860JVm) this.A00).A00(this.A01);
                    return;
                } else {
                    ((JRQ) this.A02).A00 = false;
                    C18960nH.A0N("GamesDestinationTabIGVoltronPreloadHelper", "Failed to download module %s", "instantgames");
                    return;
                }
            case 1:
                C24750yX.A0G(c60942pY, 0);
                C60962pa c60962pa3 = (C60962pa) c60942pY.A04();
                if (c60942pY.A09() && c60962pa3 != null && c60962pa3.A04) {
                    C134766Ty c134766Ty = (C134766Ty) this.A02;
                    if (c134766Ty.A0E.BW0()) {
                        C181488gO c181488gO = (C181488gO) this.A01;
                        EnumC171507zT enumC171507zT = (EnumC171507zT) this.A00;
                        synchronized (c134766Ty) {
                            try {
                                C134766Ty.A00(c134766Ty);
                                c0m4 = c134766Ty.A09.A00;
                                messagingParticlesInterface = (MessagingParticlesInterface) c0m4.get();
                                s3y = c134766Ty.A01;
                            } catch (Exception e) {
                                C18960nH.A0J("MessageEffectAnimationHandler", "Exception", e);
                            } catch (NoSuchMethodError e2) {
                                C18960nH.A0J("MessageEffectAnimationHandler", "NoSuchMethodError", e2);
                            }
                            if (s3y == null) {
                                throw AnonymousClass001.A0O();
                            }
                            messagingParticlesInterface.AC2(s3y);
                            ((MessagingParticlesInterface) c0m4.get()).CtA(c134766Ty.A03, c181488gO, enumC171507zT);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(c60942pY, 0);
                C60962pa c60962pa4 = (C60962pa) c60942pY.A04();
                if (c60942pY.A09() && c60962pa4 != null && c60962pa4.A04) {
                    C134766Ty c134766Ty2 = (C134766Ty) this.A02;
                    if (c134766Ty2.A0E.BW0()) {
                        Message message2 = (Message) this.A00;
                        Message message3 = (Message) this.A01;
                        synchronized (c134766Ty2) {
                            try {
                                C134766Ty.A00(c134766Ty2);
                                c0m42 = c134766Ty2.A09.A00;
                                messagingParticlesInterface2 = (MessagingParticlesInterface) c0m42.get();
                                s3y2 = c134766Ty2.A01;
                            } catch (Exception e3) {
                                C18960nH.A0J("MessageEffectAnimationHandler", "Exception", e3);
                            } catch (NoSuchMethodError e4) {
                                C18960nH.A0J("MessageEffectAnimationHandler", "NoSuchMethodError", e4);
                            }
                            if (s3y2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            messagingParticlesInterface2.AC2(s3y2);
                            ((MessagingParticlesInterface) c0m42.get()).CtC(c134766Ty2.A03, message2, message3);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C24750yX.A0G(c60942pY, 0);
                C3JS c3js = (C3JS) c60942pY.A04();
                if (c3js == null) {
                    c3js = new C3JS(c60942pY.A03(), null, 2);
                }
                for (AbstractC65192xK abstractC65192xK : ((C3IZ) this.A02).A04) {
                    C60912pV c60912pV = (C60912pV) this.A01;
                    if (abstractC65192xK instanceof C60832pL) {
                        C60832pL c60832pL = (C60832pL) abstractC65192xK;
                        C24750yX.A0G(c60912pV, 0);
                        Exception exc = c3js.A01;
                        if (exc != null) {
                            message = exc.getMessage();
                            if (message == null) {
                                message = AnonymousClass001.A0X(exc);
                                C24750yX.A0C(message);
                            }
                        } else {
                            message = "success";
                        }
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60832pL.A03;
                        int i = c60832pL.A00;
                        int i2 = c60912pV.A02;
                        lightweightQuickPerformanceLogger.markerPoint(i, i2, "download_batch_finish", message);
                        Integer num = c3js.A02;
                        if (num != null) {
                            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, TraceFieldType.ErrorCode, num.intValue());
                        }
                    } else if (abstractC65192xK instanceof C60852pO) {
                        StringBuilder sbA02 = AbstractC65192xK.A02(c60912pV);
                        sbA02.append(" ");
                        sbA02.append("onDownloadBatchComplete");
                        sbA02.append(" ");
                        sbA02.append("result:");
                        sbA02.append(c3js);
                        AbstractC65192xK.A03(c60912pV, (C60852pO) abstractC65192xK, sbA02);
                    }
                }
                Exception excA03 = c60942pY.A03();
                if (excA03 == null && (excA03 = c3js.A01) == null) {
                    int i3 = c3js.A00;
                    c60932pX = (C60932pX) this.A00;
                    if (i3 == 1) {
                        c69903Hz = new C69903Hz(null, null, true);
                        c60942pY2 = c60932pX.A00;
                        c60942pY2.A07(c69903Hz);
                        if (c60942pY2.A08()) {
                            C18960nH.A0G("RequestManager", "Download completed, but no result or exception is provided");
                            c60942pY2.A07(new C69903Hz(new C60962pa(null, -1, false, false), AnonymousClass001.A0T("Download completed, but no result or exception is provided"), false));
                            return;
                        }
                        return;
                    }
                    excA03 = AnonymousClass001.A0T(AbstractC10760Rg.A0V("Download failed. result code - ", i3));
                    c60962pa2 = new C60962pa(excA03, i3, false, false);
                } else {
                    C18960nH.A0Q("RequestManager", excA03, "Exception while downloading");
                    c60932pX = (C60932pX) this.A00;
                    c60962pa2 = new C60962pa(c3js.A02, excA03, c3js.A00, false, false);
                }
                c69903Hz = new C69903Hz(c60962pa2, excA03, false);
                c60942pY2 = c60932pX.A00;
                c60942pY2.A07(c69903Hz);
                if (c60942pY2.A08()) {
                }
                break;
        }
    }
}
