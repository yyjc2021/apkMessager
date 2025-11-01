package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes7.dex */
public final class HLY extends C0RQ implements C08R {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ EnumC28011By $folderName;
    public final /* synthetic */ boolean $isFromNotification;
    public final /* synthetic */ String $requestId;
    public final /* synthetic */ ImmutableSet $selectedKeys;
    public final /* synthetic */ int $unreadThreadCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HLY(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, ImmutableSet immutableSet, String str, int i, boolean z) {
        super(5);
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$folderName = enumC28011By;
        this.$isFromNotification = z;
        this.$selectedKeys = immutableSet;
        this.$unreadThreadCount = i;
        this.$requestId = str;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        AbstractC22352AkD.A1P(obj2);
        AbstractC22352AkD.A1P(obj3);
        AbstractC22352AkD.A1P(obj4);
        AbstractC22352AkD.A1P(obj5);
        AbstractC35411fv.A02(this.$context, false);
        EnumC28011By enumC28011By = this.$folderName;
        boolean z = this.$isFromNotification;
        ImmutableList immutableListAsList = this.$selectedKeys.asList();
        C24750yX.A0C(immutableListAsList);
        int i = this.$unreadThreadCount;
        String str = this.$requestId;
        if (EnumC28011By.A01.contains(enumC28011By)) {
            ((EN0) AbstractC272018e.A05(100081)).A01(z ? C39A.NOTIFICATIONS : C39A.SETTINGS, enumC28011By, immutableListAsList, str, i);
        }
        AbstractC33390Foj.A00(zA1U ? FNi.SUCCESS : FNi.FAILURE, EnumC680638i.DELETE, this.$folderName, this.$selectedKeys);
        return C0Es.A00;
    }
}
