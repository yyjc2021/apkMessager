package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.msys.thread.xma.youtube.activity.E2EEXmaYoutubePlayerScreenActivity;
import com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity;
import com.facebook.secure.securewebview.SecureWebView;

/* renamed from: X.Oyh */
/* loaded from: classes10.dex */
public final class C51713Oyh extends AbstractC36456HTr {

    /* renamed from: $t */
    public final int f3107$t;
    public final Object A00;

    public C51713Oyh(Object obj, int i) {
        this.f3107$t = i;
        this.A00 = obj;
    }

    public static Object A00(C51713Oyh c51713Oyh, Object obj) {
        C24750yX.A0G(obj, 0);
        return c51713Oyh.A00;
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public boolean Bqs(Activity activity) {
        boolean zA1C;
        switch (this.f3107$t) {
            case 0:
                zA1C = E2EEXmaYoutubePlayerScreenActivity.A1C((E2EEXmaYoutubePlayerScreenActivity) this.A00);
                break;
            case 1:
            default:
                return false;
            case 2:
                zA1C = GenericXmaYoutubePlayerScreenActivity.A1E((GenericXmaYoutubePlayerScreenActivity) this.A00);
                break;
        }
        return zA1C;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void C03(Activity activity) {
        switch (this.f3107$t) {
            case 1:
                C24750yX.A0G(activity, 0);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) activity;
                fbFragmentActivity.Co8(this);
                C22572Anr c22572Anr = (C22572Anr) this.A00;
                c22572Anr.A00 = null;
                c22572Anr.A05 = null;
                fbFragmentActivity.Co8(this);
                break;
            case 3:
                NQ2 nq2 = (NQ2) this.A00;
                NQ2.A07(nq2);
                NQ2.A06(nq2);
                break;
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void CHE(Activity activity, Intent intent) {
        switch (this.f3107$t) {
            case 0:
                E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity = (E2EEXmaYoutubePlayerScreenActivity) this.A00;
                String stringExtra = intent.getStringExtra("arg_video_id");
                if (stringExtra != null) {
                    E2EEXmaYoutubePlayerScreenActivity.A1B(e2EEXmaYoutubePlayerScreenActivity, null, stringExtra, intent.getBooleanExtra("arg_is_youtube_shorts", false), false);
                    break;
                }
                break;
            case 2:
                GenericXmaYoutubePlayerScreenActivity.A1A(intent, null, (GenericXmaYoutubePlayerScreenActivity) this.A00);
                break;
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CJK(Activity activity) {
        C51413Osp c51413Osp;
        C41668JlR c41668JlR;
        SecureWebView secureWebView;
        switch (this.f3107$t) {
            case 0:
                E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity = (E2EEXmaYoutubePlayerScreenActivity) A00(this, activity);
                if (!e2EEXmaYoutubePlayerScreenActivity.isInPictureInPictureMode()) {
                    c51413Osp = e2EEXmaYoutubePlayerScreenActivity.A01;
                    break;
                } else {
                    return;
                }
            case 1:
            default:
                return;
            case 2:
                GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity = (GenericXmaYoutubePlayerScreenActivity) A00(this, activity);
                if (!genericXmaYoutubePlayerScreenActivity.isInPictureInPictureMode()) {
                    c51413Osp = genericXmaYoutubePlayerScreenActivity.A02;
                    break;
                } else {
                    return;
                }
        }
        if (c51413Osp == null || (c41668JlR = c51413Osp.A06) == null || (secureWebView = c41668JlR.A00) == null) {
            return;
        }
        secureWebView.onPause();
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CQZ(Activity activity) {
        C51413Osp c51413Osp;
        C41668JlR c41668JlR;
        SecureWebView secureWebView;
        switch (this.f3107$t) {
            case 0:
                c51413Osp = ((E2EEXmaYoutubePlayerScreenActivity) A00(this, activity)).A01;
                break;
            case 1:
                C22572Anr c22572Anr = (C22572Anr) A00(this, activity);
                C142506lZ c142506lZ = c22572Anr.A05;
                if (c142506lZ != null) {
                    c142506lZ.Clo();
                }
                C22572Anr.A02((FragmentActivity) activity, AbstractC93764aE.A08(activity), c22572Anr);
                return;
            case 2:
                c51413Osp = ((GenericXmaYoutubePlayerScreenActivity) A00(this, activity)).A02;
                break;
            default:
                return;
        }
        if (c51413Osp == null || (c41668JlR = c51413Osp.A06) == null || (secureWebView = c41668JlR.A00) == null) {
            return;
        }
        secureWebView.onResume();
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CVj(Activity activity) {
        C51413Osp c51413Osp;
        C41668JlR c41668JlR;
        SecureWebView secureWebView;
        switch (this.f3107$t) {
            case 0:
                E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity = (E2EEXmaYoutubePlayerScreenActivity) A00(this, activity);
                c51413Osp = e2EEXmaYoutubePlayerScreenActivity.A01;
                if (c51413Osp != null) {
                    if (AbstractC22359AkK.A1Y(c51413Osp.A00.getValue())) {
                        String str = c51413Osp.A07;
                        if (str != null) {
                            E2EEXmaYoutubePlayerScreenActivity.A1B(e2EEXmaYoutubePlayerScreenActivity, (Integer) c51413Osp.A02.getValue(), str, c51413Osp.A09, c51413Osp.A0A);
                            return;
                        }
                        C24750yX.A0O("_videoId");
                        throw C0RU.createAndThrow();
                    }
                    c41668JlR = c51413Osp.A06;
                    if (c41668JlR != null || (secureWebView = c41668JlR.A00) == null) {
                        return;
                    }
                    secureWebView.onResume();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity = (GenericXmaYoutubePlayerScreenActivity) A00(this, activity);
                c51413Osp = genericXmaYoutubePlayerScreenActivity.A02;
                if (c51413Osp != null) {
                    if (AbstractC22359AkK.A1Y(c51413Osp.A00.getValue())) {
                        String str2 = c51413Osp.A07;
                        if (str2 != null) {
                            GenericXmaYoutubePlayerScreenActivity.A1C(genericXmaYoutubePlayerScreenActivity, (Integer) c51413Osp.A02.getValue(), str2, c51413Osp.A09, c51413Osp.A0A);
                            return;
                        }
                        C24750yX.A0O("_videoId");
                        throw C0RU.createAndThrow();
                    }
                    c41668JlR = c51413Osp.A06;
                    if (c41668JlR != null) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                NQ2 nq2 = (NQ2) this.A00;
                nq2.A0D();
                NQ2.A04(activity, nq2);
                return;
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CWu(Activity activity) {
        C51413Osp c51413Osp;
        FbUserSession fbUserSession;
        MutableLiveData mutableLiveData;
        Object value;
        C41668JlR c41668JlR;
        SecureWebView secureWebView;
        MutableLiveData mutableLiveData2;
        Object value2;
        C41668JlR c41668JlR2;
        SecureWebView secureWebView2;
        switch (this.f3107$t) {
            case 0:
                E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity = (E2EEXmaYoutubePlayerScreenActivity) A00(this, activity);
                C51413Osp c51413Osp2 = e2EEXmaYoutubePlayerScreenActivity.A01;
                if (c51413Osp2 != null && (c41668JlR = c51413Osp2.A06) != null && (secureWebView = c41668JlR.A00) != null) {
                    secureWebView.onPause();
                }
                C51413Osp c51413Osp3 = e2EEXmaYoutubePlayerScreenActivity.A01;
                if ((c51413Osp3 == null || (mutableLiveData = c51413Osp3.A01) == null || (value = mutableLiveData.getValue()) == null || value == CKN.A07) && (c51413Osp = e2EEXmaYoutubePlayerScreenActivity.A01) != null) {
                    fbUserSession = e2EEXmaYoutubePlayerScreenActivity.A00;
                    break;
                } else {
                    return;
                }
                break;
            case 1:
            default:
                return;
            case 2:
                GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity = (GenericXmaYoutubePlayerScreenActivity) A00(this, activity);
                C51413Osp c51413Osp4 = genericXmaYoutubePlayerScreenActivity.A02;
                if (c51413Osp4 != null && (c41668JlR2 = c51413Osp4.A06) != null && (secureWebView2 = c41668JlR2.A00) != null) {
                    secureWebView2.onPause();
                }
                C51413Osp c51413Osp5 = genericXmaYoutubePlayerScreenActivity.A02;
                if ((c51413Osp5 == null || (mutableLiveData2 = c51413Osp5.A01) == null || (value2 = mutableLiveData2.getValue()) == null || value2 == CKN.A07) && (c51413Osp = genericXmaYoutubePlayerScreenActivity.A02) != null) {
                    fbUserSession = genericXmaYoutubePlayerScreenActivity.A00;
                    break;
                } else {
                    return;
                }
                break;
            case 3:
                NQ2 nq2 = (NQ2) this.A00;
                nq2.A0B();
                NQ2.A09(nq2, AbstractC165597oP.A00(403));
                NQ2.A02(activity);
                return;
        }
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        c51413Osp.A00();
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void Cd3(Activity activity) {
        switch (this.f3107$t) {
            case 0:
                E2EEXmaYoutubePlayerScreenActivity.A1C((E2EEXmaYoutubePlayerScreenActivity) this.A00);
                break;
            case 2:
                GenericXmaYoutubePlayerScreenActivity.A1E((GenericXmaYoutubePlayerScreenActivity) this.A00);
                break;
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void onSaveInstanceState(Bundle bundle) {
        C51413Osp c51413Osp;
        MutableLiveData mutableLiveData;
        Number number;
        switch (this.f3107$t) {
            case 0:
                c51413Osp = ((E2EEXmaYoutubePlayerScreenActivity) this.A00).A01;
                break;
            case 1:
            default:
                return;
            case 2:
                c51413Osp = ((GenericXmaYoutubePlayerScreenActivity) this.A00).A02;
                break;
        }
        if (c51413Osp == null || (mutableLiveData = c51413Osp.A02) == null || (number = (Number) mutableLiveData.getValue()) == null) {
            return;
        }
        bundle.putInt("saved_arg_timestamp_secs", number.intValue());
    }
}
