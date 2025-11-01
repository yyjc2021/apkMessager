package p000X;

import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.63w */
/* loaded from: classes4.dex */
public final class C63w {
    public final C273418w A00 = C273518x.A00(98377);
    public final C273418w A01 = AbstractC93754aD.A0Q(98378);
    public final C273418w A03 = C273318u.A00(98379);
    public final C273418w A02 = AbstractC93734aB.A0a();

    @NeverInline
    public C63w() {
    }

    private final Person A00(Context context, Bitmap bitmap, ThreadKey threadKey, String str) {
        Person personBuild = new Person.Builder().setName(str).setIcon(AbstractC122055ou.A00(context, ((C41682Jlh) C273418w.A0D(this.A00)).A01(context, bitmap))).setKey(threadKey.A0z()).build();
        C24750yX.A0C(personBuild);
        return personBuild;
    }

    private final Intent A01(ThreadKey threadKey) {
        Intent intentA04 = AbstractC93754aD.A0V(this.A02).A04(threadKey);
        intentA04.putExtra("extra_thread_view_source", EnumC28021Bz.A0T.toString());
        intentA04.putExtra(AbstractC76793hO.A00(495), true);
        intentA04.putExtra(C18M.A00(12), EnumC28021Bz.A0o.toString());
        intentA04.putExtra(AbstractC76793hO.A00(458), "messenger_conversation_shortcut");
        intentA04.putExtra(AbstractC76793hO.A00(459), "messenger_conversation_shortcut");
        return intentA04;
    }

    public static final C63y A02(Context context, Bitmap bitmap, FbUserSession fbUserSession, C63w c63w, ThreadSummary threadSummary, String str) {
        Person personA03 = c63w.A03(context, bitmap, fbUserSession, threadSummary);
        CharSequence name = personA03.getName();
        if (name == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        ShortcutInfo.Builder longLived = new ShortcutInfo.Builder(context, str).setLongLabel(name).setShortLabel(name).setLongLived(true);
        Icon icon = personA03.getIcon();
        if (icon == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ShortcutInfo.Builder person = longLived.setIcon(icon).setIntent(c63w.A01(threadKey)).setPerson(personA03);
        C24750yX.A0C(person);
        C273418w.A0G(c63w.A03);
        int iA00 = C63x.A00(fbUserSession, threadSummary);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("EXTRA_IMAGE_HASH", iA00);
        person.setExtras(persistableBundle);
        ShortcutInfo shortcutInfoBuild = person.build();
        C2N6.A07(shortcutInfoBuild, "shortcutInfo");
        return new C63y(personA03, shortcutInfoBuild, threadKey, null, iA00);
    }

    public final Person A03(Context context, Bitmap bitmap, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        return A00(context, bitmap, threadKey, ((C1285463t) C273418w.A0D(this.A01)).A00(fbUserSession, threadSummary));
    }

    public final C63y A04(Context context, Bitmap bitmap, ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 3);
        Person personA00 = A00(context, bitmap, threadKey, str);
        CharSequence name = personA00.getName();
        if (name == null) {
            throw AnonymousClass001.A0O();
        }
        ShortcutInfo.Builder person = new ShortcutInfo.Builder(context, AbstractC10760Rg.A0Z("thread_shortcut_", threadKey.A0z())).setLongLabel(name).setShortLabel(name).setLongLived(true).setIcon(personA00.getIcon()).setIntent(A01(threadKey)).setPerson(personA00);
        C24750yX.A0C(person);
        ShortcutInfo shortcutInfoBuild = person.build();
        C2N6.A07(shortcutInfoBuild, "shortcutInfo");
        return new C63y(personA00, shortcutInfoBuild, threadKey, "", 0);
    }
}
