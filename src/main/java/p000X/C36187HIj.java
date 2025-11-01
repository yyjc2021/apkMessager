package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HIj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36187HIj extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2078$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final String A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36187HIj(Context context, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, InterfaceC36376HQb interfaceC36376HQb, DeleteThreadDialogFragment deleteThreadDialogFragment, C27759D2u c27759D2u, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2078$t = 1;
        this.A05 = threadKey;
        this.A03 = c0x0;
        this.A01 = deleteThreadDialogFragment;
        this.A09 = str;
        this.A06 = context;
        this.A08 = c27759D2u;
        this.A02 = fbUserSession;
        this.A07 = interfaceC36376HQb;
        this.A04 = c273418w;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        String str;
        Object obj3;
        Object obj4;
        int i;
        switch (this.f2078$t) {
            case 0:
                BSQ bsq = (BSQ) this.A04;
                C27765D3a c27765D3a = (C27765D3a) this.A08;
                FbUserSession fbUserSession = (FbUserSession) this.A06;
                SettableFuture settableFuture = (SettableFuture) this.A01;
                C36187HIj c36187HIj = new C36187HIj(fbUserSession, bsq, (InterfaceC113135Si) this.A02, (HighlightsFeedContent) this.A07, c27765D3a, (ThreadKey) this.A03, settableFuture, this.A09, interfaceC09350Kg);
                c36187HIj.A05 = obj;
                return c36187HIj;
            case 1:
                ThreadKey threadKey = (ThreadKey) this.A05;
                C0X0 c0x0 = (C0X0) this.A03;
                DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this.A01;
                String str2 = this.A09;
                Context context = (Context) this.A06;
                C27759D2u c27759D2u = (C27759D2u) this.A08;
                return new C36187HIj(context, c0x0, (FbUserSession) this.A02, (C273418w) this.A04, threadKey, (InterfaceC36376HQb) this.A07, deleteThreadDialogFragment, c27759D2u, str2, interfaceC09350Kg);
            case 2:
                obj2 = this.A08;
                str = this.A09;
                obj3 = this.A06;
                obj4 = this.A07;
                i = 2;
                break;
            default:
                obj2 = this.A08;
                str = this.A09;
                obj3 = this.A06;
                obj4 = this.A07;
                i = 3;
                break;
        }
        return new C36187HIj(obj2, obj3, obj4, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36187HIj) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:34:0x00ea
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00e5 -> B:38:0x00f9). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C36187HIj.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36187HIj(FbUserSession fbUserSession, BSQ bsq, InterfaceC113135Si interfaceC113135Si, HighlightsFeedContent highlightsFeedContent, C27765D3a c27765D3a, ThreadKey threadKey, SettableFuture settableFuture, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2078$t = 0;
        this.A04 = bsq;
        this.A08 = c27765D3a;
        this.A06 = fbUserSession;
        this.A01 = settableFuture;
        this.A07 = highlightsFeedContent;
        this.A03 = threadKey;
        this.A09 = str;
        this.A02 = interfaceC113135Si;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36187HIj(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2078$t = i;
        this.A08 = obj;
        this.A09 = str;
        this.A06 = obj2;
        this.A07 = obj3;
    }
}
