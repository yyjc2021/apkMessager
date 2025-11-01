package com.facebook.messenger.plugins.mediasendstatenotifierplugin;

import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import p000X.AbstractC09130Jc;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C47246Met;
import p000X.C52572Vr;
import p000X.EnumC55002cn;
import p000X.GSm;
import p000X.N2W;
import p000X.NLS;

/* loaded from: classes9.dex */
public final class MediaSendStateNotifierPluginSessionless extends Sessionless {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(MediaSendStateNotifierPluginSessionless.class, "mediaSendForegroundServiceLauncher", "getMediaSendForegroundServiceLauncher()Lcom/facebook/messaging/media/mediasendmonitor/service/MediaSendForegroundServiceLauncher;");
    public static final C47246Met Companion = new C47246Met();
    public static final int MEDIA_SEND_STATE_FAILED_PERMANENT = 4;
    public static final int MEDIA_SEND_STATE_FAILED_RETRYABLE = 5;
    public static final int MEDIA_SEND_STATE_INVALID = 0;
    public static final int MEDIA_SEND_STATE_IN_PROGRESS = 2;
    public static final int MEDIA_SEND_STATE_PAUSED = 1;
    public static final int MEDIA_SEND_STATE_SUCCEEDED = 3;
    public static final int MEDIA_SEND_STATE_TIMEOUT = 6;
    public static final String NOTIFICATION_TEXT_EMPTY = "";
    public static final String TAG = "MediaSendStateNotifierPluginSessionless";
    public long sessionId;
    public final C273418w mediaSendForegroundServiceLauncher$delegate = C273518x.A00(132727);
    public final C19p fbUserSessionManager = AbstractC165627oS.A0L();
    public final C52572Vr mediaSendForegroundGating = (C52572Vr) C272118f.A01(132724);

    private final NLS getMediaSendForegroundServiceLauncher() {
        return (NLS) C273418w.A0D(this.mediaSendForegroundServiceLauncher$delegate);
    }

    @Override // com.facebook.messenger.plugins.mediasendstatenotifierplugin.Sessionless
    public void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventFailure(int i, int i2, int i3, int i4) {
        String string;
        Resources resources;
        int i5;
        String str = TAG;
        Integer numValueOf = Integer.valueOf(i4);
        if (this.mediaSendForegroundGating.A00(this.fbUserSessionManager.A02())) {
            if (i4 == MEDIA_SEND_STATE_TIMEOUT) {
                NLS mediaSendForegroundServiceLauncher = getMediaSendForegroundServiceLauncher();
                long j = this.sessionId;
                Context contextA0D = C18N.A0D();
                String strA04 = NOTIFICATION_TEXT_EMPTY;
                synchronized (mediaSendForegroundServiceLauncher) {
                    C24750yX.A0G(strA04, 4);
                    if (GSm.A02.get() == j) {
                        mediaSendForegroundServiceLauncher.A04.A01("timeout", i3, i2);
                        if (strA04.length() == 0) {
                            C273418w.A0G(mediaSendForegroundServiceLauncher.A03);
                            strA04 = GSm.A04(contextA0D, NLS.A00(i3), i2);
                        }
                        C273418w.A0G(mediaSendForegroundServiceLauncher.A03);
                        String string2 = contextA0D.getString(2132025419, AbstractC22360AkL.A0q(contextA0D));
                        C24750yX.A0C(string2);
                        NLS.A01(contextA0D, mediaSendForegroundServiceLauncher, strA04, string2, 5, 0, j);
                        mediaSendForegroundServiceLauncher.A00 = 0;
                        mediaSendForegroundServiceLauncher.A01 = 0;
                        mediaSendForegroundServiceLauncher.A02 = 0;
                    }
                }
            } else {
                int i6 = MEDIA_SEND_STATE_FAILED_PERMANENT;
                if (i4 == i6 || i4 == MEDIA_SEND_STATE_FAILED_RETRYABLE) {
                    NLS mediaSendForegroundServiceLauncher2 = getMediaSendForegroundServiceLauncher();
                    long j2 = this.sessionId;
                    Context contextA0D2 = C18N.A0D();
                    String strA042 = NOTIFICATION_TEXT_EMPTY;
                    boolean zA1P = AnonymousClass001.A1P(i4, i6);
                    synchronized (mediaSendForegroundServiceLauncher2) {
                        C24750yX.A0G(strA042, 4);
                        if (GSm.A02.get() == j2) {
                            mediaSendForegroundServiceLauncher2.A04.A01(zA1P ? "fail" : "fail_retryable", i3, i2);
                            if (strA042.length() == 0) {
                                C273418w.A0G(mediaSendForegroundServiceLauncher2.A03);
                                EnumC55002cn enumC55002cnA00 = NLS.A00(i3);
                                if (zA1P) {
                                    int iOrdinal = enumC55002cnA00.ordinal();
                                    if (iOrdinal == 2) {
                                        resources = contextA0D2.getResources();
                                        i5 = R.plurals._name_removed__res_0x7f12006c;
                                    } else if (iOrdinal != 4) {
                                        strA042 = contextA0D2.getString(2132025418);
                                        C24750yX.A0C(strA042);
                                    } else {
                                        resources = contextA0D2.getResources();
                                        i5 = R.plurals._name_removed__res_0x7f120070;
                                    }
                                    strA042 = resources.getQuantityString(i5, i2);
                                    C24750yX.A0C(strA042);
                                } else {
                                    strA042 = GSm.A04(contextA0D2, enumC55002cnA00, i2);
                                }
                            }
                            if (zA1P) {
                                string = "";
                            } else {
                                C273418w.A0G(mediaSendForegroundServiceLauncher2.A03);
                                string = contextA0D2.getString(2132025419, AbstractC22360AkL.A0q(contextA0D2));
                                C24750yX.A0C(string);
                            }
                            NLS.A01(contextA0D2, mediaSendForegroundServiceLauncher2, strA042, string, 4, 0, j2);
                            mediaSendForegroundServiceLauncher2.A00 = 0;
                            mediaSendForegroundServiceLauncher2.A01 = 0;
                            mediaSendForegroundServiceLauncher2.A02 = 0;
                        }
                    }
                } else {
                    C18960nH.A0N(str, "Invalid state for failure: %d", numValueOf);
                }
            }
        }
        this.sessionId = 0L;
    }

    @Override // com.facebook.messenger.plugins.mediasendstatenotifierplugin.Sessionless
    public void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventProgress(int i, int i2, int i3, int i4) {
        if (this.mediaSendForegroundGating.A00(this.fbUserSessionManager.A02())) {
            getMediaSendForegroundServiceLauncher().A02(C18N.A0D(), NOTIFICATION_TEXT_EMPTY, i3, i2, i, this.sessionId);
        }
    }

    @Override // com.facebook.messenger.plugins.mediasendstatenotifierplugin.Sessionless
    public void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventStart(int i, int i2, int i3, int i4) {
        int i5;
        this.sessionId = AbstractC09130Jc.A00();
        if (this.mediaSendForegroundGating.A00(this.fbUserSessionManager.A02())) {
            NLS mediaSendForegroundServiceLauncher = getMediaSendForegroundServiceLauncher();
            long j = this.sessionId;
            Context contextA0D = C18N.A0D();
            String strA03 = NOTIFICATION_TEXT_EMPTY;
            synchronized (mediaSendForegroundServiceLauncher) {
                C24750yX.A0G(strA03, 4);
                mediaSendForegroundServiceLauncher.A00 = i2;
                mediaSendForegroundServiceLauncher.A01 = i3;
                mediaSendForegroundServiceLauncher.A02 = 0;
                N2W n2w = mediaSendForegroundServiceLauncher.A04;
                if (n2w.A05) {
                    if (!C273418w.A0C(n2w.A07).isMarkerOn(922164096, 1) || (i5 = n2w.A00) >= 5) {
                        n2w.A00 = 0;
                        n2w.A03 = 0;
                        n2w.A02 = 0;
                        n2w.A01 = 0;
                        n2w.A04 = 0;
                        n2w.A00 = 1;
                        C273418w.A0C(n2w.A07).markerStart(922164096, 1, false);
                        C273418w.A0C(n2w.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("start_foreground_attempt_", n2w.A00));
                        C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, "media_type_at_start", i3);
                        C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, "media_count_at_start", i2);
                        C273418w.A0C(n2w.A07).markerAnnotate(922164096, 1, "session_id", j);
                    } else {
                        n2w.A00 = i5 + 1;
                        C273418w.A0C(n2w.A07).markerPoint(922164096, 1, AbstractC10760Rg.A0V("service_start_attempt_", n2w.A00));
                    }
                }
                NotificationManager notificationManager = (NotificationManager) contextA0D.getSystemService("notification");
                C0M4 c0m4 = mediaSendForegroundServiceLauncher.A03.A00;
                c0m4.get();
                notificationManager.cancel(null, 10250);
                if (strA03.length() == 0) {
                    c0m4.get();
                    strA03 = GSm.A03(contextA0D, NLS.A00(i3), i2);
                }
                NLS.A01(contextA0D, mediaSendForegroundServiceLauncher, strA03, "", 1, 0, j);
            }
        }
    }

    @Override // com.facebook.messenger.plugins.mediasendstatenotifierplugin.Sessionless
    public void MediaSendStateNotifierPlugin_MediaSendStateNotifierEventSuccess(int i, int i2, int i3, int i4) {
        Resources resources;
        int i5;
        if (this.mediaSendForegroundGating.A00(this.fbUserSessionManager.A02())) {
            NLS mediaSendForegroundServiceLauncher = getMediaSendForegroundServiceLauncher();
            long j = this.sessionId;
            Context contextA0D = C18N.A0D();
            String quantityString = NOTIFICATION_TEXT_EMPTY;
            synchronized (mediaSendForegroundServiceLauncher) {
                C24750yX.A0G(quantityString, 4);
                if (GSm.A02.get() == j) {
                    mediaSendForegroundServiceLauncher.A04.A01("success", i3, i2);
                    if (quantityString.length() == 0) {
                        C273418w.A0G(mediaSendForegroundServiceLauncher.A03);
                        int iOrdinal = NLS.A00(i3).ordinal();
                        if (iOrdinal != 2) {
                            resources = contextA0D.getResources();
                            i5 = R.plurals._name_removed__res_0x7f120071;
                            if (iOrdinal != 4) {
                                i5 = R.plurals._name_removed__res_0x7f120069;
                            }
                        } else {
                            resources = contextA0D.getResources();
                            i5 = R.plurals._name_removed__res_0x7f12006d;
                        }
                        quantityString = resources.getQuantityString(i5, i2);
                        C24750yX.A0C(quantityString);
                    }
                    NLS.A01(contextA0D, mediaSendForegroundServiceLauncher, quantityString, "", 3, 100, j);
                    mediaSendForegroundServiceLauncher.A00 = 0;
                    mediaSendForegroundServiceLauncher.A01 = 0;
                    mediaSendForegroundServiceLauncher.A02 = 0;
                }
            }
        }
        this.sessionId = 0L;
    }

    public final C19p getFbUserSessionManager() {
        return this.fbUserSessionManager;
    }

    public final C52572Vr getMediaSendForegroundGating() {
        return this.mediaSendForegroundGating;
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public final void setSessionId(long j) {
        this.sessionId = j;
    }
}
