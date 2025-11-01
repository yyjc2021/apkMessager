package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cya, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27612Cya {
    public String A00;
    public final Context A01;
    public final View A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final SharedAlbumArgs A08;

    public C27612Cya(View view, SharedAlbumArgs sharedAlbumArgs) {
        C24750yX.A0G(view, 1);
        this.A02 = view;
        this.A08 = sharedAlbumArgs;
        Context context = view.getContext();
        this.A01 = context;
        this.A07 = AbstractC22354AkF.A0N();
        this.A03 = AbstractC22354AkF.A0O();
        C24750yX.A0C(context);
        this.A06 = C273318u.A01(context, 67082);
        this.A04 = AbstractC22354AkF.A0U(context);
        this.A05 = C273318u.A00(83174);
        this.A00 = "";
    }

    public final void A00(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93754aD.A1K(fbUserSession, str);
        new C41681s6(context);
        this.A00 = str;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        Context context2 = this.A01;
        EditText editText = new EditText(context2);
        editText.setText(SpannableStringBuilder.valueOf(this.A00));
        editText.setSingleLine(true);
        AbstractC22355AkG.A16(editText, migColorSchemeA0o);
        editText.setOnFocusChangeListener(new DFK(this, 0));
        editText.addTextChangedListener(new DEV(this, 8));
        int dimensionPixelSize = this.A02.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0);
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(1);
        linearLayout.addView(editText, layoutParams);
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A03)).A04(context);
        c23061AwOA04.A0M(2132021905);
        c23061AwOA04.A0I(linearLayout);
        c23061AwOA04.A0D(new DialogInterfaceOnClickListenerC34448GTb(linearLayout, fbUserSession, this, str, 3), 2132021904);
        DDF.A03(c23061AwOA04, linearLayout, 126, 2132018532);
        c23061AwOA04.A0H(new DialogInterfaceOnDismissListenerC42103JvW(linearLayout, 5));
        AbstractC22355AkG.A17(c23061AwOA04);
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(this.A05);
        SharedAlbumArgs sharedAlbumArgs = this.A08;
        ThreadKey threadKey = sharedAlbumArgs.A01;
        long j = sharedAlbumArgs.A00;
        C24750yX.A0G(threadKey, 1);
        C22470AmA.A05(EnumC26024CNy.ALBUM_RENAME_DIALOG, threadKey, c22470AmAA0Y, "none", "impression", null, j);
    }

    public final void A01(Context context, FbUserSession fbUserSession, Function0 function0) {
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A03)).A04(context);
        c23061AwOA04.A0M(2132021519);
        c23061AwOA04.A05(2132021518);
        DDF.A03(c23061AwOA04, this, 124, 2132018532);
        c23061AwOA04.A0D(new DBX(9, fbUserSession, function0, this), 2132021517);
        AbstractC22355AkG.A17(c23061AwOA04);
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(this.A05);
        SharedAlbumArgs sharedAlbumArgs = this.A08;
        ThreadKey threadKey = sharedAlbumArgs.A01;
        long j = sharedAlbumArgs.A00;
        C24750yX.A0G(threadKey, 1);
        C22470AmA.A05(EnumC26024CNy.ALBUM_DELETE_DIALOG, threadKey, c22470AmAA0Y, "none", "impression", null, j);
    }
}
