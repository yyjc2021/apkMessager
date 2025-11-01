package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bls, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24815Bls extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public MediaResource A02;
    public C4H5 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uri;
        C24003BXc c24003BXcA05 = C25423BwN.A05(AbstractC22352AkD.A0N(c479229a));
        FbUserSession fbUserSession = this.A00;
        C25423BwN c25423BwN = c24003BXcA05.A01;
        c25423BwN.A05 = fbUserSession;
        BitSet bitSet = c24003BXcA05.A02;
        bitSet.set(3);
        c25423BwN.A07 = this.A01;
        bitSet.set(1);
        MediaResource mediaResource = this.A02;
        if (mediaResource != null) {
            uri = mediaResource.A0F;
            if (uri == null) {
                uri = mediaResource.A0G;
            }
        } else {
            uri = null;
        }
        c25423BwN.A00 = uri;
        bitSet.set(6);
        c25423BwN.A09 = this.A09;
        bitSet.set(8);
        c25423BwN.A06 = new DP7(this);
        bitSet.set(5);
        c25423BwN.A02 = DFH.A01(this, 51);
        bitSet.set(2);
        c25423BwN.A01 = DFH.A01(this, 52);
        bitSet.set(0);
        c25423BwN.A04 = DFH.A01(this, 53);
        bitSet.set(4);
        c25423BwN.A03 = DFH.A01(this, 54);
        c25423BwN.A08 = this.A0A;
        bitSet.set(7);
        AbstractC22357AkI.A1H(c24003BXcA05, bitSet, c24003BXcA05.A03);
        return c24003BXcA05.A01;
    }
}
