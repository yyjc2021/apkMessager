package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.memories.model.MemoryViewModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DJq */
/* loaded from: classes6.dex */
public final class C28045DJq implements HMV {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    @Override // p000X.HMV
    public void DLp(C34075G3l c34075G3l) {
        Function1 c29722DxF;
        int i;
        MemoryViewModel memoryViewModel;
        C22710AqA c22710AqAA00 = ((C22711AqC) C273418w.A0D(this.A02)).A00(this.A00);
        C23908BQl c23908BQl = (C23908BQl) c34075G3l.A04;
        if (c23908BQl != null) {
            FbUserSession fbUserSession = this.A01;
            long j = c34075G3l.A03;
            long j2 = c34075G3l.A02;
            int i2 = c34075G3l.A01;
            int i3 = c34075G3l.A00;
            synchronized (c22710AqAA00) {
                C24750yX.A0G(fbUserSession, 0);
                Object obj = c23908BQl.A09;
                if (obj instanceof HighlightsFeedContent) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.HighlightsFeedContent");
                    HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
                    C22710AqA.A08(c22710AqAA00, new C29736DxU(c22710AqAA00, highlightsFeedContent, c23908BQl, i2, i3, 1, j), 0, 1, j2);
                    if (highlightsFeedContent.A01 == CLU.A0D.value && (memoryViewModel = (MemoryViewModel) highlightsFeedContent.A0q.getValue()) != null) {
                        C120065lK.A02(AbstractC22358AkJ.A0i(c22710AqAA00.A07), memoryViewModel, 6L, 5L, false);
                    }
                } else if (obj instanceof EGI) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.montage.activetabunit.ActiveTabMontageViewModel");
                    C22710AqA.A08(c22710AqAA00, new C29736DxU(c22710AqAA00, (EGI) obj, c23908BQl, i2, i3, 2, j), 0, 0, j2);
                } else {
                    if (obj instanceof ChatWithFriendsRecViewModel) {
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                        ChatWithFriendsRecViewModel chatWithFriendsRecViewModel = (ChatWithFriendsRecViewModel) obj;
                        long j3 = chatWithFriendsRecViewModel.A02;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                        String str = chatWithFriendsRecViewModel.A03.A0O;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                        int i4 = chatWithFriendsRecViewModel.A00;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                        int i5 = chatWithFriendsRecViewModel.A01;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                        EnumC51172Oe enumC51172Oe = chatWithFriendsRecViewModel.A04;
                        B22 b22 = new B22();
                        B21 b21 = new B21();
                        b21.A07("item_id", str);
                        b21.A06("thread_id", Long.valueOf(j3));
                        b22.A02(b21, "ids");
                        AbstractC22352AkD.A1A(CO2.A04, b22);
                        AbstractC22358AkJ.A17(b22, i4);
                        AbstractC22359AkK.A1F(b22, i5);
                        int iOrdinal = enumC51172Oe.ordinal();
                        b22.A01(iOrdinal != 14 ? iOrdinal != 15 ? C2w4.NONE : C2w4.RECENTLY_ACTIVE : C2w4.ACTIVE_NOW, PresenceStreamHandler.STREAM_NAME);
                        c29722DxF = new C29736DxU(c22710AqAA00, b22, c23908BQl, i2, i3, 0, j);
                        i = 1;
                    } else if (obj instanceof EnumC25900CIy) {
                        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.HighlightsViewModelItem.GenericViewModelItem");
                        int iOrdinal2 = ((EnumC25900CIy) obj).ordinal();
                        if (iOrdinal2 == 0) {
                            c29722DxF = new C29722DxF(c22710AqAA00, c23908BQl, i2, i3, j);
                            i = 13;
                        } else if (iOrdinal2 == 1) {
                            try {
                                c22710AqAA00.A01 = true;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            if (iOrdinal2 != 2) {
                                throw C18N.A16();
                            }
                            c22710AqAA00.A0D();
                        }
                    }
                    C22710AqA.A08(c22710AqAA00, c29722DxF, 0, i, j2);
                }
            }
        }
    }
}
