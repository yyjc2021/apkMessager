package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O8K implements Runnable {
    public static final String __redex_internal_original_name = "VideoSegmentTranscodeUploadOperation$3";
    public final /* synthetic */ NjL A00;

    public O8K(NjL njL) {
        this.A00 = njL;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            NjL njL = this.A00;
            CallerContext callerContext = NjL.A0N;
            C5RA c5ra = (C5RA) njL.A07.get();
            C49458Noe c49458Noe = njL.A0I;
            String str = njL.A02;
            String str2 = njL.A03;
            C46800MQn c46800MQn = new C46800MQn();
            c46800MQn.A00 = str;
            c46800MQn.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C1UK) c5ra.A01.get()).A05(NjL.A0N, c49458Noe, null, c46800MQn);
        } catch (Exception e) {
            CallerContext callerContext2 = NjL.A0N;
            NjL njL2 = this.A00;
            C18960nH.A08(NjL.class, "Cancel upload failed with sessionId %s and streamId %s", e, njL2.A02, njL2.A03);
        }
    }
}
