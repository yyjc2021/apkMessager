package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import java.lang.ref.WeakReference;

/* renamed from: X.Gkt */
/* loaded from: classes7.dex */
public final class C35119Gkt implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        CreatePromptExtensionExtras createPromptExtensionExtras;
        if (!(parcelable instanceof CreatePromptExtensionExtras) || (createPromptExtensionExtras = (CreatePromptExtensionExtras) parcelable) == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = createPromptExtensionExtras.A00;
        C24750yX.A0G(threadKey, 0);
        C23363B5j c23363B5j = new C23363B5j();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("thread_id", threadKey.A0w());
        c23363B5j.setArguments(bundleA0G);
        return c23363B5j;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A09;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
