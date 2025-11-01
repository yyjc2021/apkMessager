package p000X;

import android.net.Uri;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.base.Preconditions;

/* renamed from: X.KBf */
/* loaded from: classes8.dex */
public final class C42533KBf implements InterfaceC44272Ktt {
    public final /* synthetic */ C39189IiE A00;
    public final /* synthetic */ Long A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C42533KBf(C39189IiE c39189IiE, Long l, String str, String str2, String str3, String str4) {
        this.A00 = c39189IiE;
        this.A01 = l;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = str3;
        this.A03 = str4;
    }

    @Override // p000X.InterfaceC44272Ktt
    public void C44() {
        MediaResource mediaResourceA0p;
        C39189IiE c39189IiE = this.A00;
        C40213J5b c40213J5b = c39189IiE.A07;
        if (c40213J5b != null) {
            Preconditions.checkNotNull(c39189IiE.A00);
            Long l = this.A01;
            String str = this.A05;
            String str2 = this.A04;
            String str3 = this.A02;
            String str4 = this.A03;
            boolean z = c39189IiE.A0E;
            if (str3 == null || str4 == null) {
                mediaResourceA0p = null;
            } else {
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A02();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Preconditions.checkNotNull(uriA04);
                c5vsA00.A03(uriA04);
                c5vsA00.A0U = new MediaUploadResult(str3);
                mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
            }
            SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = c40213J5b.A03;
            swipeableSavedRepliesTrayCreationView.A0D = l;
            swipeableSavedRepliesTrayCreationView.A0A = mediaResourceA0p;
            swipeableSavedRepliesTrayCreationView.A01.setText(str);
            swipeableSavedRepliesTrayCreationView.A00.setText(str2);
            swipeableSavedRepliesTrayCreationView.A0E = z;
            SwipeableSavedRepliesTrayCreationView.A01(AbstractC36439HSu.A0I(swipeableSavedRepliesTrayCreationView), swipeableSavedRepliesTrayCreationView);
            c39189IiE.A0V(l == null ? C0RG.A01 : C0RG.A0C);
        }
    }
}
