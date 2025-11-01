package p000X;

import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.MarkThreadFields;

/* renamed from: X.4Kk */
/* loaded from: classes3.dex */
public interface InterfaceC90534Kk extends InterfaceC76373fA {
    FolderCounts ApG(EnumC28011By enumC28011By);

    ThreadsCollection BIz(EnumC28011By enumC28011By);

    long BJ0(EnumC28011By enumC28011By);

    ThreadSummary BJ9(ThreadKey threadKey);

    boolean Bbs(EnumC28011By enumC28011By);

    boolean Bbt(EnumC28011By enumC28011By);

    boolean Bbv(ThreadKey threadKey, int i);

    void Bla(MarkThreadFields markThreadFields);
}
