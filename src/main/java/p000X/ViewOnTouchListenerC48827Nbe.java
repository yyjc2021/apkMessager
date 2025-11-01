package p000X;

import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.Nbe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48827Nbe implements View.OnTouchListener {
    public C0U1 A00;
    public NOT A01;
    public C48408N3o A02;
    public List A03;
    public List A04;
    public boolean A05;
    public boolean A06;
    public static final Pattern A08 = AbstractC36436HSr.A0r("(?i)^https://(.*)\\.facebook\\.com/(flx/warn|fblynx/warn|si/linkclick/warn)/(.*)");
    public static final AnonymousClass154 A07 = new AnonymousClass154();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab A[LOOP:2: B:46:0x00a5->B:48:0x00ab, LOOP_END] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Iterator it;
        Uri uriA02;
        LVJ lvj;
        C24750yX.A0G(motionEvent, 1);
        if (motionEvent.getActionMasked() == 0) {
            C48408N3o c48408N3o = this.A02;
            if (c48408N3o.A0g) {
                c48408N3o.A01++;
            }
        }
        if (!this.A05) {
            this.A05 = true;
            if (view != 0 && (lvj = ((M1G) ((ORW) view)).A00) != null) {
                lvj.A0b = true;
            }
            Iterator it2 = this.A04.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            NOT not = this.A01;
            NOT.A01(new LU5(not, 0), not);
        }
        String url = view instanceof WebView ? ((WebView) view).getUrl() : null;
        if (this.A06) {
            it = this.A04.iterator();
            while (it.hasNext()) {
                ((InterfaceC50583Oaz) it.next()).onTouchEvent(view, motionEvent);
            }
        } else if (url != null) {
            if (!C18O.A1V(url, A08) && ((uriA02 = C0C4.A02(A07, url)) == null || !NQ1.A07(uriA02))) {
                this.A00.accept(true);
                for (LV0 lv0 : this.A03) {
                    if (!lv0.A0F) {
                        if (!lv0.A0H && !lv0.A0I && lv0.A04 != null) {
                            LV0.A01(lv0);
                        }
                    }
                    this.A06 = true;
                }
            }
            it = this.A04.iterator();
            while (it.hasNext()) {
            }
        }
        return false;
    }
}
