package p000X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.Cvu */
/* loaded from: classes6.dex */
public final class C27485Cvu {
    public final ViewGroup A00;
    public final InterfaceC60151UAv A01 = new C22713AqE(this, 2);

    public C27485Cvu(ViewGroup viewGroup) {
        this.A00 = viewGroup;
    }

    public final void A00(Fragment fragment, MetaAiRepository metaAiRepository, MailboxThreadSourceKey mailboxThreadSourceKey) {
        AbstractC93764aE.A13(fragment, mailboxThreadSourceKey, metaAiRepository);
        AbstractC42681u7.A02(null, null, new C22684Apk(metaAiRepository, this, mailboxThreadSourceKey, (Object) null, fragment, (InterfaceC09350Kg) null, 14), AbstractC22355AkG.A0E(fragment), 3);
    }
}
