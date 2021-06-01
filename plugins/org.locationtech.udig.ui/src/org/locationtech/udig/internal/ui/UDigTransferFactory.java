/** */
package org.locationtech.udig.internal.ui;

import org.eclipse.swt.dnd.FileTransfer;
import org.eclipse.swt.dnd.HTMLTransfer;
import org.eclipse.swt.dnd.TextTransfer;
import org.eclipse.swt.dnd.Transfer;
import org.eclipse.swt.dnd.URLTransfer;
import org.locationtech.udig.ui.TransferFactory;

/**
 * Registers Transfer instances we are interested in processing.
 *
 * <p>The set of transfers contributed by this instance is:
 *
 * <ul>
 *   <li>URLTransfer - used to accept URL instances from a browser
 *   <li>UDigByteAndLocalTransfer - used to throw objects around
 *   <li>FeatureTextTransfer
 *   <li>GeometryTextTransfer
 *   <li>FilterTextTransfer
 *   <li>TextTransfer
 *   <li>FileTransfer
 *   <li>HTMLTransfer </ui>
 *
 * @author jones
 */
public class UDigTransferFactory implements TransferFactory {

  /** @see org.locationtech.udig.ui.TransferFactory#getTransfers() */
  public Transfer[] getTransfers() {
    return new Transfer[] {
      URLTransfer.getInstance(),
      UDigByteAndLocalTransfer.getInstance(),
      FeatureTextTransfer.getInstance(),
      GeometryTextTransfer.getInstance(),
      FilterTextTransfer.getInstance(),
      TextTransfer.getInstance(),
      FileTransfer.getInstance(),
      HTMLTransfer.getInstance()
    };
  }
}
