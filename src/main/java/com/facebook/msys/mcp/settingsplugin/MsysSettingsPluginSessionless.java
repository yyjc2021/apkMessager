package com.facebook.msys.mcp.settingsplugin;

import com.facebook.inject.FbInjector;
import p000X.AnonymousClass001;
import p000X.C42001sh;

/* loaded from: classes2.dex */
public class MsysSettingsPluginSessionless extends Sessionless {
    private C42001sh getSharedSettings() {
        if (C42001sh.A00() == null) {
            C42001sh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
        }
        return C42001sh.A00();
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public String MsysSettingsImpl_MsysCreateCopyOfStringSetting(String str, String str2) {
        return getSharedSettings().A00.getString(str, str2);
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public boolean MsysSettingsImpl_MsysReadBooleanSetting(String str, boolean z) {
        return getSharedSettings().A00.getBoolean(str, z);
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public double MsysSettingsImpl_MsysReadDoubleSetting(String str, double d) {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public int MsysSettingsImpl_MsysReadInt32Setting(String str, int i) {
        return (int) getSharedSettings().A00.getLong(str, i);
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public long MsysSettingsImpl_MsysReadInt64Setting(String str, long j) {
        return getSharedSettings().A00.getLong(str, j);
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public boolean MsysSettingsImpl_MsysReadSettingIsNull(String str) {
        return !getSharedSettings().A00.contains(str);
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysRemoveSetting(String str) {
        getSharedSettings().A00.edit().remove(str).apply();
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysWriteBooleanSetting(String str, boolean z) {
        getSharedSettings().A00.edit().putBoolean(str, z).apply();
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysWriteDoubleSetting(String str, double d) {
        throw AnonymousClass001.A0T("Not implemented");
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysWriteInt32Setting(String str, int i) {
        getSharedSettings().A00.edit().putLong(str, i).apply();
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysWriteInt64Setting(String str, long j) {
        getSharedSettings().A00.edit().putLong(str, j).apply();
    }

    @Override // com.facebook.msys.mcp.settingsplugin.Sessionless
    public void MsysSettingsImpl_MsysWriteStringSetting(String str, String str2) {
        getSharedSettings().A00.edit().putString(str, str2).apply();
    }
}
