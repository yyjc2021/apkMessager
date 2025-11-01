package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import java.io.IOException;

/* renamed from: X.NmK */
/* loaded from: classes9.dex */
public final class C49335NmK implements C4G0, InterfaceC50454OTk, CallerContextable {
    public static final String __redex_internal_original_name = "VideoSegmentTranscodeUploadHandler";
    public FbUserSession A00;
    public HTL A01;
    public EFZ A02;
    public Mz5 A03;
    public N3R A04;
    public C5VN A05;
    public InterfaceC50553OYf A06;

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        return this.A04.A01(str);
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws IOException {
        Mz5 mz5;
        OperationResult operationResultA03;
        EnumC37701k2 enumC37701k2;
        String str;
        String str2 = c1nl.A06;
        if (!C18M.A00(2226).equals(str2)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str2);
        }
        Bundle bundle = c1nl.A00;
        MediaResource mediaResourceA09 = (MediaResource) bundle.getParcelable("mediaResource");
        InterfaceC50553OYf interfaceC50553OYf = this.A06;
        NjL njL = (NjL) interfaceC50553OYf.AsH(mediaResourceA09.A0G);
        if (njL == null) {
            C5VN c5vn = this.A05;
            if (!C5VN.A04(mediaResourceA09)) {
                mediaResourceA09 = c5vn.A09(this.A00, mediaResourceA09);
            }
            if (mediaResourceA09.A0R != C5VO.A0I) {
                enumC37701k2 = EnumC37701k2.OTHER;
                str = "MediaResource is not a video.";
            } else {
                boolean zA1S = AbstractC44810L6p.A1S(bundle, "isOutOfSpace");
                boolean zA1T = C18O.A1T((mediaResourceA09.A07 > EFZ.A00() ? 1 : (mediaResourceA09.A07 == EFZ.A00() ? 0 : -1)));
                if ((C5VN.A08(mediaResourceA09) || zA1T) && zA1S) {
                    enumC37701k2 = EnumC37701k2.OTHER;
                    str = "Not enough disk space to create new trimmed video.";
                } else {
                    HTL htl = this.A01;
                    FbUserSession fbUserSession = this.A00;
                    Context contextA00 = FbInjector.A00();
                    AbstractC272018e.A0F(htl);
                    try {
                        njL = new NjL(contextA00, fbUserSession, mediaResourceA09);
                        AbstractC272018e.A0D();
                        interfaceC50553OYf.Cju(mediaResourceA09.A0G, njL);
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
            }
            return OperationResult.A03(enumC37701k2, str);
        }
        try {
            MediaUploadResult mediaUploadResult = (MediaUploadResult) njL.A02(this.A00).get();
            if (AbstractC29281Ij.A0A(mediaUploadResult.A08)) {
                operationResultA03 = OperationResult.A03(EnumC37701k2.OTHER, "Empty fbid returned");
            } else {
                interfaceC50553OYf.BUV(mediaResourceA09.A0G);
                operationResultA03 = OperationResult.A05(mediaUploadResult);
            }
            mz5 = this.A03;
        } finally {
            try {
                mz5.A00(njL);
                return operationResultA03;
            } catch (Throwable th2) {
            }
        }
        mz5.A00(njL);
        return operationResultA03;
    }
}
