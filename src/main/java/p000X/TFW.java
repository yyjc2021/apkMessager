package p000X;

import android.text.Editable;
import android.widget.EditText;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class TFW {
    public final /* synthetic */ SIP A00;

    public TFW(SIP sip) {
        this.A00 = sip;
    }

    public void A00(Message message) {
        SIP sip = this.A00;
        TEZ tez = sip.A0D;
        if (tez != null) {
            EBB ebb = tez.A00.A09;
            ((C136726b0) ebb).A00.A1n(C5QV.A0S, message);
        }
        sip.A0h();
        TEZ tez2 = sip.A0D;
        if (tez2 != null) {
            ((C136726b0) tez2.A00.A09).A00.A1h();
        }
    }

    public void A01(MediaResource mediaResource) {
        boolean zA0Q;
        MediaResource mediaResource2;
        SIP sip = this.A00;
        TEZ tez = sip.A0D;
        if (tez != null) {
            C137026bV c137026bV = tez.A00.A06;
            C5QV c5qv = C5QV.A0S;
            C136646ar c136646ar = c137026bV.A00.A0H.A00;
            if (MimeType.A06.toString().equals(mediaResource.A0y) && (mediaResource2 = mediaResource.A0S) != null && MimeType.A03.toString().equals(mediaResource2.A0y)) {
                mediaResource = mediaResource2;
            }
            ((A25) ECG.A0t(c136646ar.A03)).A00(c136646ar.A1Y, "GIFS");
            C136646ar.A0G(c5qv, c136646ar, "gif", ImmutableList.m411of((Object) mediaResource));
        }
        C41620Jka c41620Jka = (C41620Jka) sip.A0L.getValue();
        if (sip.A02 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        EditText editText = sip.A01;
        if (editText == null) {
            zA0Q = false;
        } else {
            Editable text = editText.getText();
            C24750yX.A0C(text);
            zA0Q = AbstractC18130li.A0Q(text);
        }
        if (!C41620Jka.A01(c41620Jka)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(217));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", c41620Jka.A03);
                c62112rgA0A.A5q(zA0Q ? CO5.A0P : CO5.A0N, "send_source");
                c62112rgA0A.A7f("item_id", "");
                c62112rgA0A.A7f(AbstractC93724aA.A00(158), "");
                c62112rgA0A.Beo();
            }
        }
        sip.A0h();
    }
}
