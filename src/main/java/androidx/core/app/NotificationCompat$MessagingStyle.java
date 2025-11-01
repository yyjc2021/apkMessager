package androidx.core.app;

import android.app.Notification;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.proxygen.TraceFieldType;
import java.util.List;
import p000X.AbstractC125775vy;
import p000X.AnonymousClass001;
import p000X.C125715vs;
import p000X.C1518078k;
import p000X.C18N;
import p000X.C5VC;
import p000X.C63O;
import p000X.ENQ;
import p000X.InterfaceC161117gb;

/* loaded from: classes4.dex */
public final class NotificationCompat$MessagingStyle extends ENQ {
    public Boolean A00;
    public CharSequence A01;
    public C125715vs A02;
    public final List A03 = AnonymousClass001.A0t();
    public final List A04 = AnonymousClass001.A0t();

    public NotificationCompat$MessagingStyle(C125715vs c125715vs) {
        if (TextUtils.isEmpty(c125715vs.A01)) {
            throw AnonymousClass001.A0L("User's name must not be empty.");
        }
        this.A02 = c125715vs;
    }

    @Override // p000X.ENQ
    public String A04() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0080  */
    @Override // p000X.ENQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Bundle bundle) {
        Bundle bundleA0G;
        Parcelable parcelable;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        super.A05(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.A02.A01);
        C125715vs c125715vs = this.A02;
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putCharSequence("name", c125715vs.A01);
        IconCompat iconCompat = c125715vs.A00;
        if (iconCompat != null) {
            bundleA0G = C18N.A0G();
            switch (iconCompat.A02) {
                case -1:
                    parcelable = (Parcelable) iconCompat.A06;
                    bundleA0G.putParcelable("obj", parcelable);
                    bundleA0G.putInt("type", iconCompat.A02);
                    bundleA0G.putInt("int1", iconCompat.A00);
                    bundleA0G.putInt("int2", iconCompat.A01);
                    bundleA0G.putString("string1", iconCompat.A07);
                    colorStateList = iconCompat.A03;
                    if (colorStateList != null) {
                        bundleA0G.putParcelable("tint_list", colorStateList);
                    }
                    mode = iconCompat.A04;
                    if (mode != IconCompat.A0A) {
                        bundleA0G.putString("tint_mode", mode.name());
                        break;
                    }
                    break;
                case 0:
                default:
                    throw AnonymousClass001.A0L("Invalid icon");
                case 1:
                case 5:
                    parcelable = (Bitmap) iconCompat.A06;
                    bundleA0G.putParcelable("obj", parcelable);
                    bundleA0G.putInt("type", iconCompat.A02);
                    bundleA0G.putInt("int1", iconCompat.A00);
                    bundleA0G.putInt("int2", iconCompat.A01);
                    bundleA0G.putString("string1", iconCompat.A07);
                    colorStateList = iconCompat.A03;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.A04;
                    if (mode != IconCompat.A0A) {
                    }
                    break;
                case 2:
                case 4:
                case 6:
                    bundleA0G.putString("obj", (String) iconCompat.A06);
                    bundleA0G.putInt("type", iconCompat.A02);
                    bundleA0G.putInt("int1", iconCompat.A00);
                    bundleA0G.putInt("int2", iconCompat.A01);
                    bundleA0G.putString("string1", iconCompat.A07);
                    colorStateList = iconCompat.A03;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.A04;
                    if (mode != IconCompat.A0A) {
                    }
                    break;
                case 3:
                    bundleA0G.putByteArray("obj", (byte[]) iconCompat.A06);
                    bundleA0G.putInt("type", iconCompat.A02);
                    bundleA0G.putInt("int1", iconCompat.A00);
                    bundleA0G.putInt("int2", iconCompat.A01);
                    bundleA0G.putString("string1", iconCompat.A07);
                    colorStateList = iconCompat.A03;
                    if (colorStateList != null) {
                    }
                    mode = iconCompat.A04;
                    if (mode != IconCompat.A0A) {
                    }
                    break;
            }
        } else {
            bundleA0G = null;
        }
        bundleA0G2.putBundle("icon", bundleA0G);
        bundleA0G2.putString(TraceFieldType.Uri, c125715vs.A03);
        bundleA0G2.putString("key", c125715vs.A02);
        bundleA0G2.putBoolean("isBot", c125715vs.A04);
        bundleA0G2.putBoolean("isImportant", c125715vs.A05);
        bundle.putBundle("android.messagingStyleUser", bundleA0G2);
        bundle.putCharSequence("android.hiddenConversationTitle", this.A01);
        CharSequence charSequence = this.A01;
        if (charSequence != null && this.A00.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", charSequence);
        }
        List list = this.A03;
        if (!list.isEmpty()) {
            bundle.putParcelableArray("android.messages", C63O.A01(list));
        }
        List list2 = this.A04;
        if (!list2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", C63O.A01(list2));
        }
        Boolean bool = this.A00;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // p000X.ENQ
    public void A06(Bundle bundle) {
        super.A06(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // p000X.ENQ
    public void A07(Bundle bundle) {
        super.A07(bundle);
        List list = this.A03;
        list.clear();
        this.A02 = bundle.containsKey("android.messagingStyleUser") ? C125715vs.A00(bundle.getBundle("android.messagingStyleUser")) : new C125715vs(null, bundle.getString("android.selfDisplayName"), null, null, false, false);
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.A01 = charSequence;
        if (charSequence == null) {
            this.A01 = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            list.addAll(C63O.A00(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.A04.addAll(C63O.A00(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.A00 = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    @Override // p000X.ENQ
    public void A08(InterfaceC161117gb interfaceC161117gb) {
        C1518078k c1518078k = super.A00;
        boolean zBooleanValue = false;
        if (c1518078k == null || c1518078k.A0C.getApplicationInfo().targetSdkVersion >= 28 || this.A00 != null) {
            Boolean bool = this.A00;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else if (this.A01 != null) {
            zBooleanValue = true;
        }
        this.A00 = Boolean.valueOf(zBooleanValue);
        Notification.MessagingStyle messagingStyle = new Notification.MessagingStyle(AbstractC125775vy.A00(this.A02));
        for (C63O c63o : this.A03) {
            C125715vs c125715vs = c63o.A04;
            Notification.MessagingStyle.Message message = new Notification.MessagingStyle.Message(c63o.A05, c63o.A03, c125715vs != null ? AbstractC125775vy.A00(c125715vs) : null);
            String str = c63o.A02;
            if (str != null) {
                message.setData(str, c63o.A00);
            }
            messagingStyle.addMessage(message);
        }
        for (C63O c63o2 : this.A04) {
            C125715vs c125715vs2 = c63o2.A04;
            Notification.MessagingStyle.Message message2 = new Notification.MessagingStyle.Message(c63o2.A05, c63o2.A03, c125715vs2 != null ? AbstractC125775vy.A00(c125715vs2) : null);
            String str2 = c63o2.A02;
            if (str2 != null) {
                message2.setData(str2, c63o2.A00);
            }
            messagingStyle.addHistoricMessage(message2);
        }
        messagingStyle.setConversationTitle(this.A01);
        messagingStyle.setGroupConversation(this.A00.booleanValue());
        messagingStyle.setBuilder(((C5VC) interfaceC161117gb).A04);
    }

    public void A0A(C63O c63o) {
        if (c63o != null) {
            List list = this.A03;
            list.add(c63o);
            if (list.size() > 25) {
                list.remove(0);
            }
        }
    }

    public NotificationCompat$MessagingStyle() {
    }
}
