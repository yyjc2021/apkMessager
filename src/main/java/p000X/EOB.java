package p000X;

import android.content.Context;
import android.content.Intent;
import android.preference.Preference;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeopleActivityV2;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes7.dex */
public final class EOB extends Preference implements InterfaceC36307HNi {
    public final C273418w A00;
    public final FbUserSession A01;
    public final FKW A02;

    public EOB(Context context, FbUserSession fbUserSession, FKW fkw) {
        super(context);
        this.A01 = fbUserSession;
        this.A02 = fkw;
        this.A00 = C273318u.A00(99567);
        setLayoutResource(C01932._name_removed__res_0x7f1e059b);
    }

    @Override // p000X.InterfaceC36307HNi
    public void ABu() {
        if (getTitle() == null) {
            setTitle(2132030681);
        }
        C273418w.A0G(this.A00);
        Context context = getContext();
        FKW fkw = this.A02;
        Intent intentA0E = C18N.A0E(context, BlockPeopleActivityV2.class);
        intentA0E.putExtra("block_people_type", fkw);
        setIntent(intentA0E);
        setOnPreferenceClickListener(new C48773Nai(this, intentA0E, 4));
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        C24750yX.A0G(view, 0);
        super.onBindView(view);
        ABu();
    }
}
