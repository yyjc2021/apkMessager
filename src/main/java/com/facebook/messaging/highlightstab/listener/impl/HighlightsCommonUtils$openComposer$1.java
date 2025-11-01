package com.facebook.messaging.highlightstab.listener.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabComposerBottomSheetFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabStickersGifsBottomSheetFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C122715q4;
import p000X.C24750yX;
import p000X.C29034Dlw;
import p000X.C33331bj;
import p000X.C4D0;
import p000X.CHG;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.highlightstab.listener.impl.HighlightsCommonUtils$openComposer$1", m489f = "HighlightsCommonUtils.kt", i = {}, m490l = {359}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HighlightsCommonUtils$openComposer$1 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Lifecycle $currentFragmentLifecycle;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ HighlightsFeedContent $feedContent;
    public final /* synthetic */ C0X0 $hostFragmentManager;
    public final /* synthetic */ String $initialText;
    public final /* synthetic */ Parcelable $loggingMetadata;
    public final /* synthetic */ String $messageRecipientName;
    public final /* synthetic */ HighlightsTabComposerMode $mode;
    public final /* synthetic */ long $threadId;
    public final /* synthetic */ View $view;
    public int label;

    @DebugMetadata(m488c = "com.facebook.messaging.highlightstab.listener.impl.HighlightsCommonUtils$openComposer$1$1", m489f = "HighlightsCommonUtils.kt", i = {}, m490l = {381}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.messaging.highlightstab.listener.impl.HighlightsCommonUtils$openComposer$1$1 */
    public final class C01451 extends C0NU implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ FbUserSession $fbUserSession;
        public final /* synthetic */ HighlightsFeedContent $feedContent;
        public final /* synthetic */ C0X0 $hostFragmentManager;
        public final /* synthetic */ String $initialText;
        public final /* synthetic */ AtomicBoolean $isComposerLaunched;
        public final /* synthetic */ Parcelable $loggingMetadata;
        public final /* synthetic */ String $messageRecipientName;
        public final /* synthetic */ HighlightsTabComposerMode $mode;
        public final /* synthetic */ long $threadId;
        public final /* synthetic */ View $view;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01451(Context context, Parcelable parcelable, View view, C0X0 c0x0, FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent, HighlightsTabComposerMode highlightsTabComposerMode, String str, String str2, AtomicBoolean atomicBoolean, InterfaceC09350Kg interfaceC09350Kg, long j) {
            super(2, interfaceC09350Kg);
            this.$isComposerLaunched = atomicBoolean;
            this.$mode = highlightsTabComposerMode;
            this.$hostFragmentManager = c0x0;
            this.$feedContent = highlightsFeedContent;
            this.$view = view;
            this.$initialText = str;
            this.$messageRecipientName = str2;
            this.$loggingMetadata = parcelable;
            this.$context = context;
            this.$fbUserSession = fbUserSession;
            this.$threadId = j;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            AtomicBoolean atomicBoolean = this.$isComposerLaunched;
            HighlightsTabComposerMode highlightsTabComposerMode = this.$mode;
            C0X0 c0x0 = this.$hostFragmentManager;
            HighlightsFeedContent highlightsFeedContent = this.$feedContent;
            View view = this.$view;
            String str = this.$initialText;
            String str2 = this.$messageRecipientName;
            C01451 c01451 = new C01451(this.$context, this.$loggingMetadata, view, c0x0, this.$fbUserSession, highlightsFeedContent, highlightsTabComposerMode, str, str2, atomicBoolean, interfaceC09350Kg, this.$threadId);
            c01451.L$0 = obj;
            return c01451;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C01451) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.L$0;
                if (!this.$isComposerLaunched.getAndSet(true)) {
                    Integer num = C0RG.A00;
                    C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, AbstractC43031uk.A02(num), new C29034Dlw(this.$context, this.$fbUserSession, this.$feedContent, null, this.$threadId), c4d0);
                    this.label = 1;
                    obj = c122715q4A01.AAi(this);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            ThreadKey threadKey = (ThreadKey) obj;
            if (threadKey != null) {
                HighlightsTabComposerMode highlightsTabComposerMode = this.$mode;
                int iOrdinal = highlightsTabComposerMode.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    CHG chg = HighlightsTabStickersGifsBottomSheetFragment.A03;
                    C0X0 c0x0 = this.$hostFragmentManager;
                    HighlightsFeedContent highlightsFeedContent = this.$feedContent;
                    View view = this.$view;
                    AbstractC93754aD.A1K(c0x0, highlightsFeedContent);
                    String strA00 = AbstractC93724aA.A00(717);
                    HighlightsTabStickersGifsBottomSheetFragment.A02 = view;
                    HighlightsTabStickersGifsBottomSheetFragment highlightsTabStickersGifsBottomSheetFragment = new HighlightsTabStickersGifsBottomSheetFragment();
                    Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
                    bundleA0A.putParcelable("feed_content", highlightsFeedContent);
                    bundleA0A.putParcelable("composer_mode", highlightsTabComposerMode);
                    highlightsTabStickersGifsBottomSheetFragment.setArguments(bundleA0A);
                    highlightsTabStickersGifsBottomSheetFragment.A0x(c0x0, strA00);
                } else {
                    C33331bj c33331bj = BaseHTBottomSheetDialogFragment.A05;
                    HighlightsFeedContent highlightsFeedContent2 = this.$feedContent;
                    String str = this.$initialText;
                    View view2 = this.$view;
                    String str2 = this.$messageRecipientName;
                    Parcelable parcelable = this.$loggingMetadata;
                    HighlightsTabComposerMode highlightsTabComposerMode2 = HighlightsTabComposerMode.A04;
                    C24750yX.A0G(highlightsFeedContent2, 1);
                    C24750yX.A0G(str, 2);
                    HighlightsTabComposerBottomSheetFragment.A03 = view2;
                    HighlightsTabComposerBottomSheetFragment highlightsTabComposerBottomSheetFragment = new HighlightsTabComposerBottomSheetFragment();
                    Bundle bundleA0A2 = AbstractC22359AkK.A0A(threadKey);
                    bundleA0A2.putParcelable("feed_content", highlightsFeedContent2);
                    bundleA0A2.putString("initial_text", str);
                    bundleA0A2.putString("message_recipient_name", str2);
                    bundleA0A2.putParcelable(AbstractC93724aA.A00(163), parcelable);
                    bundleA0A2.putParcelable("composer_mode", highlightsTabComposerMode2);
                    highlightsTabComposerBottomSheetFragment.setArguments(bundleA0A2);
                    highlightsTabComposerBottomSheetFragment.A0x(this.$hostFragmentManager, AbstractC93724aA.A00(716));
                }
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HighlightsCommonUtils$openComposer$1(Context context, Parcelable parcelable, View view, C0X0 c0x0, Lifecycle lifecycle, FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent, HighlightsTabComposerMode highlightsTabComposerMode, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.$currentFragmentLifecycle = lifecycle;
        this.$mode = highlightsTabComposerMode;
        this.$hostFragmentManager = c0x0;
        this.$feedContent = highlightsFeedContent;
        this.$view = view;
        this.$initialText = str;
        this.$messageRecipientName = str2;
        this.$loggingMetadata = parcelable;
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$threadId = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Lifecycle lifecycle = this.$currentFragmentLifecycle;
        HighlightsTabComposerMode highlightsTabComposerMode = this.$mode;
        C0X0 c0x0 = this.$hostFragmentManager;
        HighlightsFeedContent highlightsFeedContent = this.$feedContent;
        View view = this.$view;
        String str = this.$initialText;
        String str2 = this.$messageRecipientName;
        return new HighlightsCommonUtils$openComposer$1(this.$context, this.$loggingMetadata, view, c0x0, lifecycle, this.$fbUserSession, highlightsFeedContent, highlightsTabComposerMode, str, str2, interfaceC09350Kg, this.$threadId);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((HighlightsCommonUtils$openComposer$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            Lifecycle lifecycle = this.$currentFragmentLifecycle;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            HighlightsTabComposerMode highlightsTabComposerMode = this.$mode;
            C0X0 c0x0 = this.$hostFragmentManager;
            HighlightsFeedContent highlightsFeedContent = this.$feedContent;
            View view = this.$view;
            String str = this.$initialText;
            String str2 = this.$messageRecipientName;
            C01451 c01451 = new C01451(this.$context, this.$loggingMetadata, view, c0x0, this.$fbUserSession, highlightsFeedContent, highlightsTabComposerMode, str, str2, atomicBoolean, null, this.$threadId);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c01451, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
