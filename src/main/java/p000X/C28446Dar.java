package p000X;

import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dar, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28446Dar implements InterfaceC22043Aef {
    public final /* synthetic */ GeneratedThemeCreationFragment A00;

    public C28446Dar(GeneratedThemeCreationFragment generatedThemeCreationFragment) {
        this.A00 = generatedThemeCreationFragment;
    }

    @Override // p000X.InterfaceC22043Aef
    public void BvY(String str) {
        C24750yX.A0G(str, 0);
        GeneratedThemeCreationFragment generatedThemeCreationFragment = this.A00;
        String strA08 = GeneratedThemeCreationFragment.A08(generatedThemeCreationFragment, str);
        C27431Cuy c27431Cuy = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
        if (generatedThemeCreationFragment.A03 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = generatedThemeCreationFragment.A0C;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27431Cuy.A00), "messenger_customthreads_submit_prompt");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A18(c62112rgA0A, threadKey);
            AbstractC22354AkF.A19(c62112rgA0A);
            AbstractC22363AkO.A1F(c62112rgA0A, threadKey, "ai_theme_null_state");
            c62112rgA0A.A5q(EnumC26012CNm.AI_GENERATED_THEME, "theme_type");
            c62112rgA0A.A7f("prompt_content", strA08);
            c62112rgA0A.Beo();
        }
        GeneratedThemeCreationFragment.A0M(generatedThemeCreationFragment, strA08);
    }
}
