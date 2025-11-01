package com.facebook.browser.lite;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.browser.lite.chrome.widgets.progressbar.BrowserLiteProgressBar;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08530Ft;
import p000X.AbstractC12120Xc;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36554HYh;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48721NNh;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C09a;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C12190Xj;
import p000X.C12400Yy;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C48408N3o;
import p000X.C49051Nfh;
import p000X.C49052Nfi;
import p000X.C49060Nfq;
import p000X.ECE;
import p000X.InterfaceC50581Oax;
import p000X.LLK;
import p000X.LVI;
import p000X.LVJ;
import p000X.LVK;
import p000X.M1G;
import p000X.MOO;
import p000X.MVK;
import p000X.MWN;
import p000X.MZ0;
import p000X.NBY;
import p000X.OY0;
import p000X.OZ4;
import p000X.OZQ;
import p000X.ViewOnTouchListenerC45174LUs;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class BrowserLiteWebChromeClient implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public int A00;
    public AlertDialog A01;
    public ContentResolver A02;
    public Intent A03;
    public Uri A04;
    public ValueCallback A05;
    public ValueCallback A06;
    public WebChromeClient.CustomViewCallback A07;
    public FrameLayout A08;
    public VideoView A09;
    public LLK A0A;
    public OZQ A0B;
    public BrowserLiteProgressBar A0C;
    public ViewOnTouchListenerC45174LUs A0D;
    public OZ4 A0E;
    public MOO A0F;
    public LVK A0G;
    public C48408N3o A0H;
    public List A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public ValueCallback A0M;
    public WebChromeClient.FileChooserParams A0N;

    private void A00(ValueCallback valueCallback) {
        if (valueCallback != null) {
            ValueCallback valueCallback2 = this.A05;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
                this.A05 = null;
            }
            this.A05 = valueCallback;
            Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(59));
            try {
                C12400Yy c12400Yy = new C12400Yy();
                FragmentActivity fragmentActivityRequireActivity = this.A0A.requireActivity();
                Uri uriA06 = C12190Xj.A01(fragmentActivityRequireActivity).A06(c12400Yy.A01(fragmentActivityRequireActivity, null, "webview_tmp_file", ".jpg"));
                AbstractC12120Xc.A01(intentA08, new Uri[]{uriA06}, true);
                this.A04 = uriA06;
                intentA08.putExtra("output", uriA06);
            } catch (IOException unused) {
                NBY.A01.A05("failed to create secure URI for camera to write to", new Object[0]);
                this.A05 = null;
                this.A04 = null;
            }
            try {
                C09a.A00().A09().A0A(this.A0A.requireActivity(), intentA08, 4);
            } catch (ActivityNotFoundException unused2) {
                NBY.A01.A05("failed to resolve activity", new Object[0]);
                this.A05 = null;
                this.A04 = null;
            }
        }
    }

    private void A01(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        if (valueCallback == null || fileChooserParams == null) {
            return;
        }
        ValueCallback valueCallback2 = this.A05;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.A05 = null;
        }
        this.A05 = valueCallback;
        try {
            this.A0A.startActivityForResult(fileChooserParams.createIntent(), 2);
        } catch (ActivityNotFoundException unused) {
            NBY.A01.A05("failed to resolve activity", new Object[0]);
            this.A05 = null;
        }
    }

    public static void A02(BrowserLiteWebChromeClient browserLiteWebChromeClient, int i) {
        browserLiteWebChromeClient.A0A.A0P();
        OZ4 oz4 = browserLiteWebChromeClient.A0E;
        if (oz4 != null) {
            oz4.setProgress(i);
        } else {
            browserLiteWebChromeClient.A0C.setProgress(i);
        }
        MOO moo = browserLiteWebChromeClient.A0F;
        List list = browserLiteWebChromeClient.A0I;
        if (list != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onProgressChanged", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC50581Oax) it.next()).onProgressChanged(i);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
    }

    public static boolean A03(Activity activity) {
        return AbstractC08530Ft.A00(activity, AbstractC22351AkC.A00(0)) == 0;
    }

    public static boolean A04(Activity activity) {
        return AnonymousClass001.A1O(AbstractC08530Ft.A00(activity, AbstractC93724aA.A00(5))) && AnonymousClass001.A1O(AbstractC08530Ft.A00(activity, AbstractC93724aA.A00(1)));
    }

    public void A05() {
        try {
            FrameLayout frameLayout = this.A08;
            if (frameLayout.getVisibility() != 8) {
                VideoView videoView = this.A09;
                if (videoView != null) {
                    videoView.stopPlayback();
                    this.A09 = null;
                }
                WebChromeClient.CustomViewCallback customViewCallback = this.A07;
                if (customViewCallback != null) {
                    try {
                        customViewCallback.onCustomViewHidden();
                    } catch (Exception e) {
                        C18960nH.A0J("BrowserLiteWebChromeClient", "Exception in onCustomViewHidden", e);
                    }
                    this.A07 = null;
                }
                frameLayout.setVisibility(8);
                AbstractC22355AkG.A0B(this.A0A.requireActivity()).setSystemUiVisibility(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                try {
                    try {
                        frameLayout.removeAllViews();
                    } catch (Exception unused) {
                        frameLayout.removeAllViews();
                    }
                } catch (Exception e2) {
                    C18960nH.A0J("BrowserLiteWebChromeClient", "Exception in removeAllViews", e2);
                }
            }
            ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = this.A0D;
            if (viewOnTouchListenerC45174LUs != null) {
                AbstractC93744aC.A17(viewOnTouchListenerC45174LUs.A00);
                MZ0 mz0 = viewOnTouchListenerC45174LUs.A02;
                if (mz0.A03 || mz0.A04) {
                    return;
                }
                mz0.A00(viewOnTouchListenerC45174LUs);
            }
        } catch (Throwable unused2) {
        }
    }

    public void A06(int i, int[] iArr) {
        LLK llk = this.A0A;
        FragmentActivity activity = llk.getActivity();
        if (i == 3) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    if (Build.VERSION.SDK_INT < 34 || activity == null || !A03(activity)) {
                        return;
                    }
                    AbstractC165607oQ.A1D(llk.A07, R.string._name_removed__res_0x7f140062, 0);
                    return;
                }
            }
            A01(this.A0M, this.A0N);
        } else {
            if (i != 4) {
                if (i == 5) {
                    int length = iArr.length;
                    for (int i3 = 0; i3 < length && iArr[i3] == 0; i3++) {
                    }
                    return;
                }
                return;
            }
            if (iArr.length <= 0 || iArr[0] != 0) {
                return;
            } else {
                A00(this.A0M);
            }
        }
        this.A0M = null;
        this.A0N = null;
    }

    public void A07(LVK lvk, int i) {
        this.A00 = i;
        LVI lviA03 = LLK.A03(lvk);
        if (lviA03 != null) {
            lvk.A0H();
            lviA03.A0A(lvk);
            if (lviA03.A0M && i == 100) {
                LLK llk = lviA03.A05;
                if (llk.A1Q.indexOf(lvk) == 0) {
                    C48408N3o c48408N3o = llk.A0f;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c48408N3o.A0g) {
                        c48408N3o.A0E = jCurrentTimeMillis;
                    }
                }
            }
        }
        M1G m1g = ((LVJ) lvk).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        if (m1g.getVisibility() == 0) {
            A02(this, i);
            LVK lvk2 = this.A0G;
            if (lvk2.A0U) {
                MVK mvkA00 = LVK.A00(lvk2);
                if (mvkA00.A04) {
                    if (mvkA00.A03) {
                        if (mvkA00.A05) {
                            return;
                        } else {
                            mvkA00.A05 = true;
                        }
                    }
                    MWN mwn = mvkA00.A01.A0B;
                    Integer num = C0RG.A00;
                    Context context = mvkA00.A00;
                    C24750yX.A0G(context, 1);
                    C49060Nfq c49060Nfq = new C49060Nfq();
                    c49060Nfq.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mwn.A00(null, c49060Nfq, num, num);
                    C49051Nfh c49051Nfh = new C49051Nfh();
                    c49051Nfh.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mwn.A00(null, c49051Nfh, num, num);
                    if (mvkA00.A02) {
                        C49052Nfi c49052Nfi = new C49052Nfi();
                        c49052Nfi.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mwn.A00(null, c49052Nfi, num, num);
                    }
                }
            }
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        try {
            A05();
        } catch (Throwable unused) {
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            A05();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x003f, code lost:
    
        A01(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0042, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onShowFileChooser(LVK lvk, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        String[] strArr;
        int i;
        FragmentActivity activity = this.A0A.getActivity();
        if (activity == null) {
            return false;
        }
        boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
        boolean zA1O = AnonymousClass001.A1O(AbstractC08530Ft.A00(activity, "android.permission.CAMERA"));
        if (zIsCaptureEnabled) {
            if (zA1O) {
                A00(valueCallback);
                return true;
            }
            strArr = new String[]{"android.permission.CAMERA"};
            i = 4;
        } else if (Build.VERSION.SDK_INT >= 33) {
            strArr = (Build.VERSION.SDK_INT >= 33 || this.A0A.A07.getApplicationInfo().targetSdkVersion < 33) ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{AbstractC93724aA.A00(5), AbstractC93724aA.A00(1)};
            i = 3;
        } else if (Build.VERSION.SDK_INT >= 33) {
            i = 3;
        }
        AbstractC36554HYh.A06(activity, strArr, i);
        this.A0M = valueCallback;
        this.A0N = fileChooserParams;
        return true;
    }

    public void openFileChooser(ValueCallback valueCallback, String str) {
        openFileChooser(valueCallback, str, "");
    }

    public void openFileChooser(ValueCallback valueCallback, String str, String str2) {
        this.A06 = valueCallback;
        Intent intentA08 = AnonymousClass001.A08(ECE.A00(10));
        intentA08.addCategory(AbstractC165597oP.A00(75));
        intentA08.setType(str);
        try {
            this.A0A.startActivityForResult(intentA08, 1);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
