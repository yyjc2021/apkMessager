package com.facebook.msys.mcp.filemanagerplugin;

import android.net.Uri;
import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.FileManager;
import com.facebook.valueholder.ValueHolder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0C4;
import p000X.C18960nH;

/* loaded from: classes4.dex */
public class MsysFileManagerPluginSessionless extends Sessionless {
    public static final String TAG = "MsysFileManagerPluginSessionless";

    public static String A00(String str, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str.startsWith("/")) {
            sbA0k.append("file://");
        }
        sbA0k.append(str);
        if (z && !str.endsWith("/")) {
            sbA0k.append("/");
        }
        return sbA0k.toString();
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    /* renamed from: MsysFileManagerImpl_MsysFileManagerClearURLResourcePropertyCacheFileSize */
    public void mo290xdeb08b57(Uri uri) {
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public List MsysFileManagerImpl_MsysFileManagerCopyContentsOfDirectoryAtURL(Uri uri) throws MsysError {
        if (!FileManager.sInitialized) {
            throw new MsysError("FileManagerInitializationError", 0, null);
        }
        String[] strArrListDirectory = FileManager.listDirectory(uri.toString());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (String str : strArrListDirectory) {
            arrayListA0t.add(C0C4.A04(A00(str, false)));
        }
        return arrayListA0t;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerCopyFile(Uri uri, Uri uri2, ValueHolder valueHolder) throws MsysError {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        FileManager.copyFile(uri.toString(), uri2.toString());
        return true;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public Uri MsysFileManagerImpl_MsysFileManagerCopyHomeDirectoryURL() {
        return null;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public Uri MsysFileManagerImpl_MsysFileManagerCreateCacheDirectory(String str) throws MsysError {
        if (FileManager.sInitialized) {
            return C0C4.A04(A00(FileManager.createCacheDirectory(str), true));
        }
        throw AbstractC93764aE.A0L();
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public byte[] MsysFileManagerImpl_MsysFileManagerCreateDataWithContentsOfFile(Uri uri, int i, ValueHolder valueHolder) throws MsysError {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        C06D.A02(uri);
        return FileManager.readFile(uri.toString());
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerCreateDirectory(Uri uri) throws MsysError {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        FileManager.createDirectory(uri.toString());
        return true;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    /* renamed from: MsysFileManagerImpl_MsysFileManagerCreateStringWithContentsOfFile */
    public String mo291x37f791a3(Uri uri, int i, ValueHolder valueHolder) throws MsysError {
        if (FileManager.sInitialized) {
            return new String(FileManager.readFile(uri.toString()), StandardCharsets.UTF_8);
        }
        throw new MsysError("FileManagerInitializationError", 0, null);
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public Uri MsysFileManagerImpl_MsysFileManagerCreateTemporaryDirectoryURL() {
        if (FileManager.sInitialized) {
            return C0C4.A04(A00(FileManager.mCacheDir.toString(), true));
        }
        C18960nH.A0E(TAG, "FileManager is not initialized");
        return null;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerDeleteDatabaseFile(Uri uri) {
        return MsysFileManagerImpl_MsysFileManagerDeleteItem(uri);
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerDeleteItem(Uri uri) throws MsysError {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        FileManager.deleteItem(uri.toString());
        return true;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerIsItemDirectory(Uri uri) {
        if (FileManager.sInitialized) {
            return FileManager.isDirectory(uri.toString());
        }
        C18960nH.A0E(TAG, "FileManager is not initialized");
        return false;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerItemExists(Uri uri) {
        if (FileManager.sInitialized) {
            return FileManager.itemExists(uri.toString());
        }
        C18960nH.A0E(TAG, "FileManager is not initialized");
        return false;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerMoveFile(Uri uri, Uri uri2, ValueHolder valueHolder, ValueHolder valueHolder2) throws MsysError {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        FileManager.moveFile(uri.toString(), uri2.toString());
        return true;
    }

    @Override // com.facebook.msys.mcp.filemanagerplugin.Sessionless
    public boolean MsysFileManagerImpl_MsysFileManagerWriteDataToFile(byte[] bArr, Uri uri, ValueHolder valueHolder, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, MsysError, InvocationTargetException {
        if (!FileManager.sInitialized) {
            throw AbstractC93764aE.A0L();
        }
        FileManager.writeDataToFile(bArr, uri.toString(), z);
        return true;
    }
}
