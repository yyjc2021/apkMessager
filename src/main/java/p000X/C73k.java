package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata.CcDeprecationComposerBlockMetadata;
import redex.C$StoreFenceHelper;

/* renamed from: X.73k, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73k implements InterfaceC164047lU {
    public static final C73k A00 = new C73k();
    public static final AnonymousClass289 A01 = CcDeprecationComposerBlockMetadata.A06;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        TreeWithGraphQL treeWithGraphQLA02;
        C24750yX.A0G(interfaceC162797jO, 0);
        ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
        if (threadMetadataB03 == null || (treeWithGraphQLA02 = threadMetadataB03.A00.A02(930903576)) == null) {
            return null;
        }
        TreeWithGraphQL treeWithGraphQLA01 = treeWithGraphQLA02.A01(1223088227);
        C24750yX.A0G(treeWithGraphQLA01, 1);
        AnonymousClass289 anonymousClass289 = CcDeprecationComposerBlockMetadata.A06;
        String strA0B = treeWithGraphQLA01.A0B(-815905284);
        String strA0B2 = treeWithGraphQLA01.A0B(1082060480);
        String strA0B3 = treeWithGraphQLA01.A0B(-546384996);
        String strA0B4 = treeWithGraphQLA01.A0B(-1957286624);
        String strA0B5 = treeWithGraphQLA01.A0B(-47177258);
        String strA0B6 = treeWithGraphQLA01.A0B(110371416);
        CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata = new CcDeprecationComposerBlockMetadata();
        ccDeprecationComposerBlockMetadata.A00 = strA0B;
        ccDeprecationComposerBlockMetadata.A01 = strA0B2;
        ccDeprecationComposerBlockMetadata.A02 = strA0B3;
        ccDeprecationComposerBlockMetadata.A03 = strA0B4;
        ccDeprecationComposerBlockMetadata.A04 = strA0B5;
        ccDeprecationComposerBlockMetadata.A05 = strA0B6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ccDeprecationComposerBlockMetadata;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
