package com.facebook.messaging.navigation.plugins.drawerfoldersections.settingsfoldersection;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import p000X.BRK;
import p000X.C0RG;
import p000X.C22598AoH;
import p000X.C24750yX;
import p000X.C2TA;
import p000X.C32640FSv;
import p000X.HNK;

/* loaded from: classes7.dex */
public final class SettingsDrawerFolderSectionImplementation {
    public Context A00;
    public FbUserSession A01;
    public HNK A02;
    public C32640FSv A03;
    public C22598AoH A04;

    public final BRK A00() {
        Integer num = C0RG.A1O;
        C32640FSv c32640FSv = this.A03;
        ArrayList arrayListApF = c32640FSv.A00.A00.ApF(C2TA.A01);
        C24750yX.A0C(arrayListApF);
        return new BRK(null, num, C0RG.A01, null, null, null, arrayListApF, false);
    }
}
