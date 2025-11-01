package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;

/* renamed from: X.Gb9 */
/* loaded from: classes7.dex */
public final class C34536Gb9 implements InterfaceC44202Ksk {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ Spanned A02;
    public final /* synthetic */ ClickableSpan A03;
    public final /* synthetic */ C0X0 A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ Message A06;
    public final /* synthetic */ GKU A07;
    public final /* synthetic */ C181488gO A08;
    public final /* synthetic */ C135486Wt A09;
    public final /* synthetic */ EnumC93794aH A0A;

    public C34536Gb9(Context context, Uri uri, Spanned spanned, ClickableSpan clickableSpan, C0X0 c0x0, FbUserSession fbUserSession, Message message, GKU gku, C181488gO c181488gO, C135486Wt c135486Wt, EnumC93794aH enumC93794aH) {
        this.A07 = gku;
        this.A05 = fbUserSession;
        this.A01 = uri;
        this.A00 = context;
        this.A04 = c0x0;
        this.A0A = enumC93794aH;
        this.A06 = message;
        this.A08 = c181488gO;
        this.A09 = c135486Wt;
        this.A03 = clickableSpan;
        this.A02 = spanned;
    }

    @Override // p000X.InterfaceC44202Ksk
    public boolean onMenuItemClick(MenuItem menuItem) throws NumberFormatException {
        GKU gku;
        FbUserSession fbUserSession;
        Message message;
        Uri uriFromParts;
        Context context;
        EnumC93794aH enumC93794aH;
        String str;
        if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b0df3) {
            if (menuItem.getItemId() == R.id._name_removed__res_0x7f0b0df5) {
                gku = this.A07;
                fbUserSession = this.A05;
                Uri uri = this.A01;
                C273418w c273418w = C140926iV.A0Q;
                message = null;
                uriFromParts = EnumC32458FLa.A00.A00(uri) != EnumC32458FLa.A0C ? null : Uri.fromParts("sms", uri.getSchemeSpecificPart(), null);
                context = this.A00;
                enumC93794aH = this.A0A;
                if (uriFromParts != null) {
                    str = null;
                }
            } else {
                if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b0df2) {
                    if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b0df4) {
                        return false;
                    }
                    CharSequence charSequenceA00 = GKU.A00(this.A02, this.A03);
                    Object systemService = this.A00.getSystemService("clipboard");
                    Preconditions.checkNotNull(systemService);
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Link", charSequenceA00));
                    return true;
                }
                CharSequence charSequenceA002 = GKU.A00(this.A02, this.A03);
                if (charSequenceA002 != null) {
                    Context context2 = this.A00;
                    String string = charSequenceA002.toString();
                    Intent intentA08 = AnonymousClass001.A08("android.intent.action.INSERT_OR_EDIT");
                    intentA08.putExtra("phone", string);
                    intentA08.setType("vnd.android.cursor.item/contact");
                    C09a.A00().A06().A0B(context2, intentA08);
                    return true;
                }
            }
            return true;
        }
        gku = this.A07;
        fbUserSession = this.A05;
        uriFromParts = this.A01;
        context = this.A00;
        enumC93794aH = this.A0A;
        message = this.A06;
        ThreadSummary threadSummary = this.A08.A05;
        str = threadSummary == null ? null : threadSummary.A1s;
        GKU.A01(context, uriFromParts, fbUserSession, message, gku, enumC93794aH, str);
        return true;
    }
}
