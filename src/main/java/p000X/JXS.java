package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JXS {
    public RecyclerView A00;
    public FbUserSession A01;
    public C36477HUt A02;
    public K5E A03;
    public HTL A04;
    public HTL A05;
    public HTL A06;
    public HTL A07;
    public HTL A08;
    public C0M4 A09;
    public MediaPickerEnvironment A0A;
    public C40287J8i A0B;
    public JM3 A0C;
    public JQ0 A0D;
    public JUS A0E;
    public JQ2 A0F;
    public C37520HsF A0G;
    public JQC A0H;
    public C6HV A0I;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40296J8r A00(MediaPickerEnvironment mediaPickerEnvironment, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = mediaPickerEnvironment.A0B;
        boolean z5 = mediaPickerEnvironment.A0A;
        boolean z6 = mediaPickerEnvironment.A0C;
        int i = mediaPickerEnvironment.A00;
        boolean z7 = mediaPickerEnvironment.A05;
        boolean z8 = mediaPickerEnvironment.A09;
        boolean z9 = mediaPickerEnvironment.A0F;
        if (!z) {
            z3 = z6 ? false : true;
        }
        boolean z10 = mediaPickerEnvironment.A06;
        boolean z11 = mediaPickerEnvironment.A08;
        boolean z12 = mediaPickerEnvironment.A0J;
        ThreadKey threadKey = mediaPickerEnvironment.A01;
        C40296J8r c40296J8r = new C40296J8r();
        c40296J8r.A02 = z;
        c40296J8r.A0B = z;
        c40296J8r.A0A = z2;
        c40296J8r.A09 = z4;
        c40296J8r.A08 = z5;
        c40296J8r.A0C = z6;
        c40296J8r.A00 = i;
        c40296J8r.A03 = z3;
        c40296J8r.A04 = z7;
        c40296J8r.A07 = z8;
        c40296J8r.A0D = z9;
        c40296J8r.A05 = z10;
        c40296J8r.A06 = z11;
        c40296J8r.A0E = z12;
        c40296J8r.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40296J8r;
    }

    public void A01(boolean z) {
        JM7 jm7;
        JM3 jm3;
        InterfaceC44521Ky3 interfaceC44521Ky3;
        JM3 jm32;
        C6HV c6hv;
        JM3 jm33;
        JXR jxr;
        Folder folder;
        JQ0 jq0;
        JUS jus = this.A0E;
        if (jus == null || (jm7 = jus.A05) == null || (jm3 = jm7.A00.A0C) == null || (interfaceC44521Ky3 = jm3.A00.A0Q) == null || !interfaceC44521Ky3.BW5()) {
            return;
        }
        if (!jus.A08 || z) {
            jus.A08 = true;
            JM8 jm8 = jus.A06;
            if (jm8 != null && (jq0 = jm8.A00.A0D) != null) {
                jq0.A01.A09(jq0.A00, C0RG.A00);
            }
            C34698Gdq c34698Gdq = jus.A03;
            c34698Gdq.A00 = new C37832HyR(jus);
            c34698Gdq.A06 = new C40631JLz(100);
            JM7 jm72 = jus.A05;
            String str = (jm72 == null || (jm33 = jm72.A00.A0C) == null || (jxr = jm33.A00.A0P) == null || (folder = jxr.A06) == null) ? null : folder.A04;
            MediaPickerEnvironment mediaPickerEnvironment = jus.A04;
            boolean z2 = mediaPickerEnvironment.A0N;
            boolean z3 = mediaPickerEnvironment.A0O;
            boolean z4 = !mediaPickerEnvironment.A0P;
            MediaResourceSendSource mediaResourceSendSource = (jm72 == null || (jm32 = jm72.A00.A0C) == null || (c6hv = jm32.A00.A0U) == null) ? JUS.A09 : new MediaResourceSendSource(AbstractC157977az.A01(c6hv, 3, false), C5VZ.A07, null);
            Preconditions.checkNotNull(mediaResourceSendSource);
            JQC jqc = jus.A07;
            if (!jqc.A00) {
                C273418w.A0C(jqc.A01).markerPoint(5505178, "media_load_start");
            }
            c34698Gdq.DCN(new LocalMediaLoaderParams(mediaResourceSendSource, str, Integer.MAX_VALUE, z2, z4, z3));
        }
    }
}
