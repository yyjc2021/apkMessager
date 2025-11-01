package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;

/* renamed from: X.E5w */
/* loaded from: classes6.dex */
public final class C30033E5w extends AbstractC23450v7 {
    public final /* synthetic */ MetaAiDigestComposerLayout A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30033E5w(MetaAiDigestComposerLayout metaAiDigestComposerLayout, Object obj) {
        super(obj);
        this.A00 = metaAiDigestComposerLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0119 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC23450v7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Object obj, Object obj2) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C22518Amw c22518Amw;
        C23932BRj c23932BRj = (C23932BRj) obj2;
        C23932BRj c23932BRj2 = (C23932BRj) obj;
        MetaAiDigestComposerLayout metaAiDigestComposerLayout = this.A00;
        boolean z6 = c23932BRj2.A06;
        boolean z7 = c23932BRj.A06;
        if (z6 != z7) {
            MetaAiDigestComposerLayout.A02(metaAiDigestComposerLayout, MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout).A01, z7);
        }
        boolean z8 = c23932BRj2.A02;
        boolean z9 = c23932BRj.A02;
        if (z8 == z9 || !z9) {
            f = c23932BRj2.A00;
            f2 = c23932BRj.A00;
            if (f == f2) {
                String str = "composerScrimViewStubHolder";
                C43961wV c43961wV = metaAiDigestComposerLayout.A05;
                if (f2 == 0.0f) {
                    if (c43961wV != null) {
                        c43961wV.A03();
                        z = c23932BRj2.A04;
                        z2 = c23932BRj.A04;
                        if (z != z2) {
                            String str2 = "montageViewerQuickRepliesOverlayViewStubHolder";
                            C43961wV c43961wV2 = metaAiDigestComposerLayout.A06;
                            if (z2) {
                                if (c43961wV2 != null) {
                                    c43961wV2.A04();
                                    C43961wV c43961wV3 = metaAiDigestComposerLayout.A06;
                                    if (c43961wV3 != null) {
                                        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = (MontageViewerQuickRepliesOverlay) AbstractC93744aC.A09(c43961wV3);
                                        montageViewerQuickRepliesOverlay.A02 = C29962E3d.A00(metaAiDigestComposerLayout, 31);
                                        FbUserSession fbUserSession = metaAiDigestComposerLayout.A00;
                                        if (fbUserSession == null) {
                                            str2 = "fbUserSession";
                                        } else {
                                            montageViewerQuickRepliesOverlay.A0B(fbUserSession);
                                            montageViewerQuickRepliesOverlay.A0C(false, true);
                                        }
                                    }
                                }
                                C24750yX.A0O(str2);
                            } else {
                                if (c43961wV2 != null) {
                                    c43961wV2.A03();
                                }
                                C24750yX.A0O(str2);
                            }
                        }
                        z3 = c23932BRj2.A03;
                        z4 = c23932BRj.A03;
                        if (z3 != z4) {
                            C43961wV c43961wV4 = metaAiDigestComposerLayout.A0A;
                            str = "staxComposerHolder";
                            if (z4) {
                                if (c43961wV4 != null) {
                                    LithoView lithoView = (LithoView) AbstractC93744aC.A09(c43961wV4);
                                    C41681s6 c41681s6 = lithoView.A0A;
                                    if (c41681s6 != null) {
                                        try {
                                            Fragment fragmentA02 = C0X0.A02(metaAiDigestComposerLayout);
                                            C4D0 c4d0 = metaAiDigestComposerLayout.A0D;
                                            if (c4d0 == null) {
                                                str = "coroutineScope";
                                            } else {
                                                AbstractC42681u7.A02(null, null, new C22561Ang(metaAiDigestComposerLayout, lithoView, fragmentA02, c41681s6, (InterfaceC09350Kg) null, 26), c4d0, 3);
                                                C43961wV c43961wV5 = metaAiDigestComposerLayout.A0A;
                                                if (c43961wV5 != null) {
                                                    c43961wV5.A04();
                                                }
                                            }
                                        } catch (IllegalStateException unused) {
                                        }
                                    }
                                }
                            } else if (c43961wV4 != null) {
                                if (c43961wV4.A05()) {
                                    LithoView lithoView2 = (LithoView) AbstractC93744aC.A09(c43961wV4);
                                    lithoView2.A0m();
                                    lithoView2.A0y();
                                }
                                C43961wV c43961wV6 = metaAiDigestComposerLayout.A0A;
                                if (c43961wV6 != null) {
                                    c43961wV6.A03();
                                    C43961wV c43961wV7 = metaAiDigestComposerLayout.A0B;
                                    if (c43961wV7 == null) {
                                        str = "staxOverlayContainerHolder";
                                    } else {
                                        c43961wV7.A03();
                                        AbstractC22363AkO.A10(metaAiDigestComposerLayout);
                                    }
                                }
                            }
                        }
                        if (z2 || !z9 || z4) {
                            z5 = true;
                        } else {
                            z5 = false;
                            if (c23932BRj.A05) {
                            }
                        }
                        c22518Amw = metaAiDigestComposerLayout.A02;
                        if (c22518Amw != null) {
                            C23127Axe c23127Axe = (C23127Axe) ((B3Z) c22518Amw.A00).A05.getValue();
                            if (z5) {
                                c23127Axe.A01();
                                return;
                            } else {
                                c23127Axe.A00();
                                return;
                            }
                        }
                        return;
                    }
                    C24750yX.A0O(str);
                } else {
                    if (c43961wV != null) {
                        c43961wV.A04();
                        C43961wV c43961wV8 = metaAiDigestComposerLayout.A05;
                        if (c43961wV8 != null) {
                            c43961wV8.A01().setOnClickListener(DFG.A00(metaAiDigestComposerLayout, 15));
                            C43961wV c43961wV9 = metaAiDigestComposerLayout.A05;
                            if (c43961wV9 != null) {
                                c43961wV9.A01().setAlpha(f2 * 0.65f);
                                z = c23932BRj2.A04;
                                z2 = c23932BRj.A04;
                                if (z != z2) {
                                }
                                z3 = c23932BRj2.A03;
                                z4 = c23932BRj.A03;
                                if (z3 != z4) {
                                }
                                if (z2) {
                                    z5 = true;
                                }
                                c22518Amw = metaAiDigestComposerLayout.A02;
                                if (c22518Amw != null) {
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
            } else {
                z = c23932BRj2.A04;
                z2 = c23932BRj.A04;
                if (z != z2) {
                }
                z3 = c23932BRj2.A03;
                z4 = c23932BRj.A03;
                if (z3 != z4) {
                }
                if (z2) {
                }
                c22518Amw = metaAiDigestComposerLayout.A02;
                if (c22518Amw != null) {
                }
            }
        } else {
            C43961wV c43961wV10 = metaAiDigestComposerLayout.A07;
            if (c43961wV10 != null) {
                if (c43961wV10.A06()) {
                    C43961wV c43961wV11 = metaAiDigestComposerLayout.A07;
                    if (c43961wV11 != null) {
                        ((MontageViewerReactionsComposerView) c43961wV11.A01()).A02.A04();
                    }
                }
                f = c23932BRj2.A00;
                f2 = c23932BRj.A00;
                if (f == f2) {
                }
            }
            C24750yX.A0O("montageViewerReactionsComposerViewStubHolder");
        }
        throw C0RU.createAndThrow();
    }
}
