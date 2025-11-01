package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.google.common.base.Preconditions;
import kotlin.enums.EnumEntries;

/* renamed from: X.G5l */
/* loaded from: classes7.dex */
public final class C34104G5l {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public TriState A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC44610KzU A06;
    public C41703Jm6 A07;
    public C33883FxY A08;
    public C43961wV A09;
    public CharSequence A0A;

    public static final void A00(C34104G5l c34104G5l) throws Resources.NotFoundException {
        String string;
        c34104G5l.A09.A04();
        CharSequence charSequence = c34104G5l.A0A;
        if (charSequence != null) {
            string = String.valueOf(charSequence);
        } else {
            C30599EVn c30599EVn = c34104G5l.A08.A00;
            Preconditions.checkNotNull(c30599EVn.mArguments);
            string = c30599EVn.mArguments.getString("global_search_param_tag");
            if (string == null) {
                string = "";
            }
        }
        C41703Jm6 c41703Jm6 = c34104G5l.A07;
        FbUserSession fbUserSession = c34104G5l.A02;
        C24750yX.A0F(string);
        c41703Jm6.A01(fbUserSession, string);
        C30599EVn c30599EVn2 = c34104G5l.A08.A00;
        EnumEntries enumEntries = EnumC32536FOm.A01;
        C30599EVn.A05(c30599EVn2, string, false);
    }
}
