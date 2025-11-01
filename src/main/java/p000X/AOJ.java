package p000X;

import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertPhotoPreviewEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AOJ implements C4LW {
    public final /* synthetic */ C137236bs A00;
    public final /* synthetic */ C76F A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public AOJ(C137236bs c137236bs, C76F c76f, boolean z) {
        this.A01 = c76f;
        this.A02 = z;
        this.A00 = c137236bs;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C76F c76f = this.A01;
        InputContentInfoCompat inputContentInfoCompat = c76f.A01;
        if ((c76f.A00 & 1) != 0) {
            try {
                inputContentInfoCompat.releasePermission();
            } catch (Exception unused) {
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error converting commit content uri ");
        C18960nH.A0H(AbstractC93724aA.A00(259), AnonymousClass001.A0b(inputContentInfoCompat.getContentUri(), sbA0k), th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C137236bs c137236bs;
        SendMessageEvent sendMessageEventA00;
        C118365ha c118365ha = (C118365ha) obj;
        C76F c76f = this.A01;
        InputContentInfoCompat inputContentInfoCompat = c76f.A01;
        if ((c76f.A00 & 1) != 0) {
            try {
                inputContentInfoCompat.releasePermission();
            } catch (Exception unused) {
            }
        }
        if (c118365ha == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error converting commit content uri ");
            C18960nH.A0E(AbstractC93724aA.A00(259), AnonymousClass001.A0b(inputContentInfoCompat.getContentUri(), sbA0k));
            return;
        }
        Photo photoA08 = new C5WZ(c118365ha).A08();
        if (AbstractC130786Dh.A00(photoA08 != null ? photoA08.A0F : null) || !this.A02) {
            c137236bs = this.A00;
            String strA0j = c118365ha.A0A;
            if (strA0j == null) {
                strA0j = AbstractC93744aC.A0j();
                c118365ha.A0A = strA0j;
            }
            Photo photoA082 = new C5WZ(c118365ha).A08();
            String str = AbstractC130786Dh.A00(photoA082 != null ? photoA082.A0F : null) ? "gif" : "image";
            AnonymousClass813 anonymousClass813 = new AnonymousClass813();
            anonymousClass813.A03(str);
            anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A03));
            anonymousClass813.A01(strA0j.hashCode());
            anonymousClass813.A02(AbstractC18180ln.A0g(strA0j));
            AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
            sendMessageEventA00 = AbstractC1519979g.A00(c118365ha, AbstractC147366u7.A00(C0RG.A00), null);
        } else {
            c137236bs = this.A00;
            ImmutableList immutableList = new C5WZ(c118365ha).A01;
            C24750yX.A0G(immutableList, 1);
            InsertPhotoPreviewEvent insertPhotoPreviewEvent = new InsertPhotoPreviewEvent();
            insertPhotoPreviewEvent.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            sendMessageEventA00 = insertPhotoPreviewEvent;
        }
        AbstractC167517se.A02(c137236bs, sendMessageEventA00);
    }
}
