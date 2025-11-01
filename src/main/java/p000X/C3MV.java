package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3MV */
/* loaded from: classes2.dex */
public final class C3MV {
    public final C273418w A00 = C273518x.A00(65574);
    public final ImmutableList A01;

    public C3MV() {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) A03());
        GCj gCj = new GCj();
        gCj.A01(((HT1) C273418w.A0D(this.A00)).getString(2132033341));
        gCj.A00("\u1f6cb");
        gCj.A00 = 0;
        builder.add((Object) new SpeakeasyTopicModel(gCj));
        GCj gCjA00 = A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(new GCj(), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033342), "\u26a1\ufe0f"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033338), "\u1f917"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033340), "\u1f334"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033339), "\u1f393"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033334), "\u1f57a"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033350), "\u1f4aa"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033332), "\u2615\ufe0f"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033348), "\u1f379"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033344), "\u1f37d"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033336), "\u1f495"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033347), "\u1f4da"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033349), "\u1f4fa"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033337), "\u1f3b2"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033346), "\u1f60e"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033335), "\u1f958"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033333), "\u1f382"), builder, ((HT1) C273418w.A0D(this.A00)).getString(2132033345), "\u2600\ufe0f");
        gCjA00.A01(((HT1) C273418w.A0D(this.A00)).getString(2132033343));
        gCjA00.A00("\u1f3a4");
        gCjA00.A00 = 0;
        builder.add((Object) new SpeakeasyTopicModel(gCjA00));
        this.A01 = builder.build();
    }

    public static GCj A00(GCj gCj, ImmutableList.Builder builder, String str, String str2) {
        gCj.A01(str);
        gCj.A00(str2);
        gCj.A00 = 0;
        builder.add((Object) new SpeakeasyTopicModel(gCj));
        return new GCj();
    }

    public static final String A01() throws Resources.NotFoundException {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        Name name = C18P.A0Y().A0a;
        String strA00 = name.firstName;
        if ((strA00 == null || strA00.length() == 0) && (strA00 = name.A00()) == null) {
            strA00 = "";
        }
        C24750yX.A0I(contextA00, strA00);
        String string = contextA00.getResources().getString(2132033352, strA00);
        return string == null ? "" : string;
    }

    public static final String A02(C3MV c3mv) throws Resources.NotFoundException {
        HT1 ht1 = (HT1) C273418w.A0D(c3mv.A00);
        Name name = C18P.A0Y().A0a;
        String strA00 = name.firstName;
        if ((strA00 == null || strA00.length() == 0) && (strA00 = name.A00()) == null) {
            strA00 = "";
        }
        String string = ht1.getString(2132033323, strA00);
        C24750yX.A0C(string);
        return string;
    }

    public final SpeakeasyTopicModel A03() {
        GCj gCj = new GCj();
        gCj.A01(A01());
        gCj.A00("\u1f44b");
        gCj.A03 = true;
        gCj.A00 = 0;
        return new SpeakeasyTopicModel(gCj);
    }
}
