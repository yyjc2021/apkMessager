package p000X;

/* loaded from: classes9.dex */
public enum MKO implements AnonymousClass088 {
    SBX_ONBOARDING("sbx_onboarding"),
    SBX_NEW_GAME_LOADING("sbx_new_game_loading"),
    /* JADX INFO: Fake field, exist only in values array */
    SBX_SETTINGS("sbx_settings"),
    /* JADX INFO: Fake field, exist only in values array */
    SBX_ENV_OVERRIDING("sbx_env_overriding"),
    /* JADX INFO: Fake field, exist only in values array */
    SBX_BACKEND("sbx_backend"),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_INIT_HANDLER("platform_init_handler");

    public final String mValue;

    MKO(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
