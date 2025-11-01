package com.facebook.msys.mcp.localizationplugin;

import com.facebook.msys.mci.Localization;
import java.util.List;
import p000X.C18N;

/* loaded from: classes2.dex */
public class MsysLocalizationPluginSessionless extends Sessionless {
    @Override // com.facebook.msys.mcp.localizationplugin.Sessionless
    public String MsysLocalizationImpl_MsysLocalizationCopy(String str, String str2, List list) {
        return Localization.getLocalizedString(str, str2, list == null ? new String[0] : C18N.A1b(list, list.size()));
    }

    @Override // com.facebook.msys.mcp.localizationplugin.Sessionless
    public String MsysLocalizationImpl_MsysLocalizationCopyV2(long j, List list) {
        return Localization.getLocalizedStringV2(j, list == null ? C18N.A1Z() : list.toArray());
    }
}
